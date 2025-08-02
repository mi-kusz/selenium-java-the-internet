import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.*;

public class JavaScriptAlertsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/javascript_alerts";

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

    private WebElement getAlertButton()
    {
        return webDriver.findElement(By.xpath("//ul/li[1]/button"));
    }

    private WebElement getConfirmButton()
    {
        return webDriver.findElement(By.xpath("//ul/li[2]/button"));
    }

    private WebElement getPromptButton()
    {
        return webDriver.findElement(By.xpath("//ul/li[3]/button"));
    }

    private WebElement getResultElement()
    {
        return webDriver.findElement(By.id("result"));
    }

    @Test
    public void testButtonsAreDisplayed()
    {
        WebElement alertButton = getAlertButton();
        WebElement confirmButton = getConfirmButton();
        WebElement promptButton = getPromptButton();

        assertTrue(alertButton.isDisplayed());
        assertTrue(confirmButton.isDisplayed());
        assertTrue(promptButton.isDisplayed());
    }

    @Test
    public void testAlert()
    {
        WebElement alertButton = getAlertButton();
        WebElement resultElement = getResultElement();

        alertButton.click();

        Alert alert = webDriver.switchTo().alert();

        assertEquals("I am a JS Alert", alert.getText());

        alert.accept();

        assertEquals("You successfully clicked an alert", resultElement.getText());
    }

    @Test
    public void testConfirmAccept()
    {
        WebElement confirmButton = getConfirmButton();
        WebElement resultElement = getResultElement();

        confirmButton.click();

        Alert alert = webDriver.switchTo().alert();

        assertEquals("I am a JS Confirm", alert.getText());

        alert.accept();

        assertEquals("You clicked: Ok", resultElement.getText());
    }

    @Test
    public void testConfirmCancel()
    {
        WebElement confirmButton = getConfirmButton();
        WebElement resultElement = getResultElement();

        confirmButton.click();

        Alert alert = webDriver.switchTo().alert();

        assertEquals("I am a JS Confirm", alert.getText());

        alert.dismiss();

        assertEquals("You clicked: Cancel", resultElement.getText());
    }

    @Test
    public void testPromptAccept()
    {
        WebElement promptButton = getPromptButton();
        WebElement resultElement = getResultElement();
        String message = "Test message 123!";

        promptButton.click();

        Alert alert = webDriver.switchTo().alert();

        assertEquals("I am a JS prompt", alert.getText());

        alert.sendKeys(message);
        alert.accept();

        assertEquals("You entered: " + message, resultElement.getText());
    }

    @Test
    public void testPromptCancel()
    {
        WebElement promptButton = getPromptButton();
        WebElement resultElement = getResultElement();

        promptButton.click();

        Alert alert = webDriver.switchTo().alert();

        assertEquals("I am a JS prompt", alert.getText());

        alert.dismiss();

        assertEquals("You entered: null", resultElement.getText());
    }
}
