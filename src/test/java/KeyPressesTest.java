import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.*;

public class KeyPressesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/key_presses";

    private final String precedingText = "You entered: ";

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
        return webDriver.findElement(By.id("target"));
    }

    private WebElement getResult()
    {
        return webDriver.findElement(By.id("result"));
    }

    @Test
    public void testResultIsBlankInitially()
    {
        WebElement result = getResult();

        assertTrue(result.getText().isBlank());
    }

    @Test
    public void testResultShowsInputCharacter()
    {
        WebElement input = getInput();
        WebElement result = getResult();

        input.sendKeys("A");

        assertEquals(precedingText + "A", result.getText());
    }

    @Test
    public void testResultShowsUppercase()
    {
        WebElement input = getInput();
        WebElement result = getResult();

        String message = "a";

        input.sendKeys(message);

        assertNotEquals(precedingText + message, result.getText());
        assertEquals(precedingText + message.toUpperCase(), result.getText());
    }

    @Test
    public void testResultShowsLastCharacter()
    {
        WebElement input = getInput();
        WebElement result = getResult();

        String message = "qwertyuiop123sdm";
        String expected = Character.toString(message.charAt(message.length() - 1)).toUpperCase();

        input.sendKeys(message);

        assertEquals(precedingText + expected, result.getText());
    }

    @Test
    public void testResultShowsSpecialCharacters()
    {
        WebElement input = getInput();
        WebElement result = getResult();

        input.sendKeys(Keys.ARROW_UP);
        assertEquals(precedingText + "UP", result.getText());

        input.sendKeys(Keys.ARROW_DOWN);
        assertEquals(precedingText + "DOWN", result.getText());

        input.sendKeys(Keys.ARROW_LEFT);
        assertEquals(precedingText + "LEFT", result.getText());

        input.sendKeys(Keys.ARROW_RIGHT);
        assertEquals(precedingText + "RIGHT", result.getText());

        input.sendKeys(Keys.ARROW_UP);
        assertEquals(precedingText + "UP", result.getText());

        input.sendKeys(Keys.BACK_SPACE);
        assertEquals(precedingText + "BACK_SPACE", result.getText());

        input.sendKeys(Keys.SHIFT);
        assertEquals(precedingText + "SHIFT", result.getText());

        input.sendKeys(",");
        assertEquals(precedingText + "COMMA", result.getText());

        input.sendKeys(".");
        assertEquals(precedingText + "PERIOD", result.getText());

        input.sendKeys("/");
        assertEquals(precedingText + "SLASH", result.getText());
    }
}
