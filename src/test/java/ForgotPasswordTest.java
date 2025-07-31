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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ForgotPasswordTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/forgot_password";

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

    private WebElement getInput()
    {
        return webDriver.findElement(By.id("email"));
    }

    private WebElement getButton()
    {
        return webDriver.findElement(By.id("form_submit"));
    }

    @Test
    public void testElementsAreDisplayed()
    {
        WebElement input = getInput();
        WebElement button = getButton();

        assertTrue(input.isDisplayed());
        assertTrue(button.isDisplayed());
    }

    @Test
    public void testButtonText()
    {
        WebElement button = getButton();

        assertEquals("Retrieve password", button.getText());
    }

    @Test
    public void testRetrieveWithoutAnyInput()
    {
        WebElement button = getButton();
        button.click();

        WebElement header = webDriver.findElement(By.tagName("h1"));
        assertTrue(header.isDisplayed());
        assertEquals("Internal Server Error", header.getText());
    }

    @Test
    public void testRetrieve()
    {
        WebElement input = getInput();
        WebElement button = getButton();

        input.sendKeys("test@example.com");
        button.click();

        WebElement header = webDriver.findElement(By.tagName("h1"));
        assertTrue(header.isDisplayed());
        assertEquals("Internal Server Error", header.getText());
    }
}
