import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AddRemoveElementsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/add_remove_elements/";

    @BeforeAll
    public static void setupClass()
    {
        WebDriverManager.firefoxdriver().setup();

        firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--headless");
    }

    @BeforeEach
    public void setup()
    {
        webDriver = new FirefoxDriver(firefoxOptions);
        webDriver.get(url);
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getAddButton()
    {
        return webDriver.findElement(By.xpath("//button[text()='Add Element']"));
    }

    private List<WebElement> getDeleteButtons()
    {
        return webDriver.findElements(By.className("added-manually"));
    }

    @Test
    public void testZeroDeleteButtons()
    {
        List<WebElement> deleteButtons = getDeleteButtons();

        assertTrue(deleteButtons.isEmpty());
    }

    @Test
    public void testAddSingleDeleteButton()
    {
        WebElement addButton = getAddButton();
        addButton.click();

        List<WebElement> deleteButtons = getDeleteButtons();

        assertEquals(1, deleteButtons.size());
    }

    @Test
    public void testAddAndRemoveSingleDeleteButton()
    {
        WebElement addButton = getAddButton();
        addButton.click();

        getDeleteButtons().getFirst().click();

        List<WebElement> deleteButtons = getDeleteButtons();

        assertTrue(deleteButtons.isEmpty());
    }

    @Test
    public void testAddManyRemoveSingleDeleteButton()
    {
        int buttonsNumber = 5;

        WebElement addButton = getAddButton();

        for (int i = 0; i < buttonsNumber; ++i)
        {
            addButton.click();
        }

        getDeleteButtons().getFirst().click();

        List<WebElement> deleteButtons = getDeleteButtons();

        assertEquals(buttonsNumber - 1, deleteButtons.size());
    }

    @Test
    public void testAddManyRemoveManyDeleteButtons()
    {
        int buttonsNumber = 5;

        WebElement addButton = getAddButton();

        for (int i = 0; i < buttonsNumber; ++i)
        {
            addButton.click();
        }

        for (WebElement deleteButton : getDeleteButtons())
        {
            deleteButton.click();
        }

        List<WebElement> deleteButtons = getDeleteButtons();

        assertTrue(deleteButtons.isEmpty());
    }

    @Test
    public void testAddingAndRemovingCycles()
    {
        int cyclesNumber = 10;

        WebElement addButton = getAddButton();

        for (int i = 0; i < cyclesNumber; ++i)
        {
            addButton.click();

            List<WebElement> deleteButtons = getDeleteButtons();
            assertEquals(1, deleteButtons.size());

            deleteButtons.getFirst().click();
            assertTrue(getDeleteButtons().isEmpty());
        }
    }

    @Test
    public void testClickDeleteButtonThatDoesNotExist()
    {
        WebElement addButton = getAddButton();
        addButton.click();

        List<WebElement> deleteButtons = getDeleteButtons();

        deleteButtons.getFirst().click();
        assertThrows(StaleElementReferenceException.class, () -> deleteButtons.getFirst().click());
    }

    @Test
    public void testAddButtonIsDisplayed()
    {
        WebElement addButton = getAddButton();
        assertTrue(addButton.isDisplayed());
    }

    @Test
    public void testDeleteButtonsAreDisplayed()
    {
        int buttonsNumber = 10;

        WebElement addButton = getAddButton();

        for (int i = 0; i < buttonsNumber; ++i)
        {
            addButton.click();
        }

        List<WebElement> deleteButtons = getDeleteButtons();

        for (WebElement deleteButton : deleteButtons)
        {
            assertTrue(deleteButton.isDisplayed());
        }
    }
}
