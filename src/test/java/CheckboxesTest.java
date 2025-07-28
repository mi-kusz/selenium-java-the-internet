import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheckboxesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/checkboxes";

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

    private List<WebElement> getCheckboxes()
    {
        return webDriver.findElements(By.cssSelector("input[type='checkbox']"));
    }

    @Test
    public void testCheckboxNumber()
    {
        List<WebElement> checkboxes = getCheckboxes();

        assertEquals(2, checkboxes.size());
    }

    @Test
    public void testCheckboxesVisibility()
    {
        List<WebElement> checkboxes = getCheckboxes();

        for (WebElement checkbox : checkboxes)
        {
            assertTrue(checkbox.isDisplayed());
        }
    }

    @Test
    public void testInitialCheckboxesState()
    {
        List<WebElement> checkboxes = getCheckboxes();

        WebElement checkbox1 = checkboxes.getFirst();
        WebElement checkbox2 = checkboxes.getLast();

        assertFalse(checkbox1.isSelected());
        assertTrue(checkbox2.isSelected());
    }

    @Test
    public void testStateChange()
    {
        List<WebElement> checkboxes = getCheckboxes();

        WebElement checkbox1 = checkboxes.getFirst();
        WebElement checkbox2 = checkboxes.getLast();

        checkbox1.click();
        checkbox2.click();

        assertTrue(checkbox1.isSelected());
        assertFalse(checkbox2.isSelected());
    }

    @Test
    public void testMultipleStateChanges()
    {
        List<WebElement> checkboxes = getCheckboxes();
        WebElement checkbox1 = checkboxes.getFirst();

        checkbox1.click();
        checkbox1.click();

        assertFalse(checkbox1.isSelected());
    }
}
