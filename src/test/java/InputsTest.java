import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.*;

public class InputsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/inputs";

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
        return webDriver.findElement(By.tagName("input"));
    }

    private int getValue(WebElement input)
    {
        String text = input.getAttribute("value");

        assertNotNull(text);
        return Integer.parseInt(text);
    }

    @Test
    public void testInitialValueIsBlank()
    {
        WebElement input = getInput();
        String text = input.getAttribute("value");
        assertNotNull(text);
        assertTrue(text.isBlank());
    }

    @Test
    public void testDefaultNumericValueIsZero()
    {
        WebElement input = getInput();
        input.sendKeys(Keys.ARROW_UP);
        input.sendKeys(Keys.ARROW_DOWN);

        int currentValue = getValue(input);

        assertEquals(0, currentValue);
    }

    @Test
    public void testArrowUpIncreasesValue()
    {
        int repeats = 10;

        WebElement input = getInput();

        for (int i = 0; i < repeats; ++i)
        {
            input.sendKeys(Keys.ARROW_UP);
        }

        int currentValue = getValue(input);

        assertEquals(repeats, currentValue);
    }

    @Test
    public void testArrowDownDecreaseValue()
    {
        int repeats = 10;

        WebElement input = getInput();

        for (int i = 0; i < repeats; ++i)
        {
            input.sendKeys(Keys.ARROW_DOWN);
        }

        int currentValue = getValue(input);

        assertEquals(-repeats, currentValue);
    }

    @Test
    public void testArrowsWorkOnFloats()
    {
        WebElement input = getInput();

        input.sendKeys("0.5");
        input.sendKeys(Keys.ARROW_UP);

        int currentValue = getValue(input);

        assertEquals(1, currentValue);

        input.clear();
        input.sendKeys("-0.5");
        input.sendKeys(Keys.ARROW_DOWN);

        currentValue = getValue(input);

        assertEquals(-1, currentValue);
    }

    @Test
    public void testNonNumericValueIsInvalid()
    {
        WebElement input = getInput();

        input.sendKeys("qwertyu");

        assertThrows(NumberFormatException.class, () -> getValue(input));
    }

    @Test
    public void testBigNumber()
    {
        int number = Integer.MAX_VALUE;

        WebElement input = getInput();
        input.sendKeys(Integer.toString(number));

        int result = getValue(input);

        assertEquals(number, result);
    }

    @Test
    public void testSmallNumber()
    {
        int number = Integer.MIN_VALUE;

        WebElement input = getInput();
        input.sendKeys(Integer.toString(number));

        int result = getValue(input);

        assertEquals(number, result);
    }
}
