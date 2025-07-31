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

import static org.junit.jupiter.api.Assertions.*;

public class FormAuthenticationTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/login";

    private final String validUsername = "tomsmith";
    private final String validPassword = "SuperSecretPassword!";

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

    private WebElement getUsernameInput()
    {
        return webDriver.findElement(By.id("username"));
    }

    private WebElement getPasswordInput()
    {
        return webDriver.findElement(By.id("password"));
    }

    private WebElement getButton()
    {
        return webDriver.findElement(By.tagName("button"));
    }

    private WebElement getFlash()
    {
        return webDriver.findElement(By.id("flash"));
    }

    private String getClasses(WebElement element)
    {
        return element.getAttribute("class").trim();
    }

    @Test
    public void testElementsAreDisplayed()
    {
        WebElement usernameInput = getUsernameInput();
        WebElement passwordInput = getPasswordInput();
        WebElement button = getButton();

        assertTrue(usernameInput.isDisplayed());
        assertTrue(passwordInput.isDisplayed());
        assertTrue(button.isDisplayed());
    }

    @Test
    public void testButtonText()
    {
        WebElement button = getButton();

        String buttonText = button.findElement(By.tagName("i")).getText();

        assertEquals("Login", buttonText);
    }

    @Test
    public void testBlankInputs()
    {
        WebElement button = getButton();
        button.click();

        WebElement flash = getFlash();

        assertTrue(flash.isDisplayed());
        assertEquals("flash error", getClasses(flash));
        assertTrue(flash.getText().contains("Your username is invalid!"));
    }

    @Test
    public void testWrongLoginData()
    {
        WebElement usernameInput = getUsernameInput();
        WebElement passwordInput = getPasswordInput();

        usernameInput.sendKeys("abc");
        passwordInput.sendKeys("abc");

        WebElement button = getButton();
        button.click();

        WebElement flash = getFlash();

        assertTrue(flash.isDisplayed());
        assertEquals("flash error", getClasses(flash));
        assertTrue(flash.getText().contains("Your username is invalid!"));
    }

    @Test
    public void testWrongPasswordData()
    {
        WebElement usernameInput = getUsernameInput();
        WebElement passwordInput = getPasswordInput();

        usernameInput.sendKeys(validUsername);
        passwordInput.sendKeys("abc");

        WebElement button = getButton();
        button.click();

        WebElement flash = getFlash();

        assertTrue(flash.isDisplayed());
        assertEquals("flash error", getClasses(flash));
        assertTrue(flash.getText().contains("Your password is invalid!"));
    }

    @Test
    public void testValidLoginData()
    {
        WebElement usernameInput = getUsernameInput();
        WebElement passwordInput = getPasswordInput();

        usernameInput.sendKeys(validUsername);
        passwordInput.sendKeys(validPassword);

        WebElement button = getButton();
        button.click();

        WebElement flash = getFlash();

        assertTrue(flash.isDisplayed());
        assertEquals("flash success", getClasses(flash));
        assertTrue(flash.getText().contains("You logged into a secure area!"));
    }

    @Test
    public void testFlashDisappearsAfterRefresh()
    {
        WebElement button = getButton();
        button.click();

        WebElement flash = getFlash();
        assertTrue(flash.isDisplayed());

        webDriver.navigate().refresh();

        assertThrows(NoSuchElementException.class, this::getFlash);
    }
}
