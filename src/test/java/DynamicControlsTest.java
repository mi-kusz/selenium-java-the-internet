import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class DynamicControlsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/dynamic_controls";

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

    private WebElement getCheckboxForm()
    {
        return webDriver.findElement(By.cssSelector("form#checkbox-example"));
    }

    private WebElement getInputForm()
    {
        return webDriver.findElement(By.cssSelector("form#input-example"));
    }

    private WebElement getButton(WebElement form)
    {
        return form.findElement(By.tagName("button"));
    }

    private WebElement getInput(WebElement form)
    {
        return form.findElement(By.tagName("input"));
    }

    @Test
    public void testCheckboxFormInitialState()
    {
        WebElement checkboxForm = getCheckboxForm();
        WebElement button = getButton(checkboxForm);
        WebElement checkbox = getInput(checkboxForm);

        assertTrue(button.isDisplayed());
        assertTrue(checkbox.isDisplayed());

        assertEquals("Remove", button.getText());
        assertFalse(checkbox.isSelected());
    }

    @Test
    public void testCheckboxFormButtonChangesState()
    {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));

        WebElement checkboxForm = getCheckboxForm();
        WebElement button = getButton(checkboxForm);
        WebElement checkbox = getInput(checkboxForm);

        button.click();

        wait.until(ExpectedConditions.invisibilityOf(checkbox));

        assertEquals("Add", button.getText());
        assertThrows(NoSuchElementException.class, () -> getInput(checkboxForm));
    }

    @Test
    public void testCheckboxStateChangeMultipleTimes()
    {
        int repeats = 5;

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));

        WebElement checkboxForm = getCheckboxForm();
        WebElement button = getButton(checkboxForm);
        WebElement checkbox = getInput(checkboxForm);

        for (int i = 0; i < repeats; ++i)
        {
            button.click();

            if (i % 2 == 0)
            {
                wait.until(ExpectedConditions.invisibilityOf(checkbox));
                assertEquals("Add", button.getText());
                assertThrows(NoSuchElementException.class, () -> getInput(checkboxForm));
            }
            else
            {
                wait.until(ExpectedConditions.presenceOfNestedElementLocatedBy(checkboxForm, By.tagName("input")));
                checkbox = getInput(checkboxForm);

                assertEquals("Remove", button.getText());
                assertTrue(checkbox.isDisplayed());
            }
        }
    }

    @Test
    public void testInputFormInitialState()
    {
        WebElement inputForm = getInputForm();
        WebElement button = getButton(inputForm);
        WebElement input = getInput(inputForm);

        assertTrue(button.isDisplayed());
        assertTrue(input.isDisplayed());

        assertEquals("Enable", button.getText());
        assertFalse(input.isEnabled());
    }

    @Test
    public void testInputFormButtonChangesState()
    {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));

        WebElement inputForm = getInputForm();
        WebElement button = getButton(inputForm);
        WebElement input = getInput(inputForm);

        button.click();

        wait.until(ExpectedConditions.elementToBeClickable(input));

        assertEquals("Disable", button.getText());
        assertTrue(input.isEnabled());
    }

    @Test
    public void testInputStateChangeMultipleTimes()
    {
        int repeats = 5;

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));

        WebElement inputForm = getInputForm();
        WebElement button = getButton(inputForm);
        WebElement input = getInput(inputForm);

        for (int i = 0; i < repeats; ++i)
        {
            button.click();

            if (i % 2 == 0)
            {
                wait.until(ExpectedConditions.elementToBeClickable(input));
                assertEquals("Disable", button.getText());
                assertTrue(input.isEnabled());
            }
            else
            {
                wait.until(webDriver1 -> !input.isEnabled());
                assertEquals("Enable", button.getText());
                assertFalse(input.isEnabled());
            }
        }
    }
}
