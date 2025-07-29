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
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DropdownTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/dropdown";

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

    private Select getSelect()
    {
        WebElement dropdown = webDriver.findElement(By.id("dropdown"));
        return new Select(dropdown);
    }

    @Test
    public void testOptionsNumber()
    {
        Select select = getSelect();
        List<WebElement> options = select.getOptions();

        assertEquals(3, options.size());
    }

    @Test
    public void testAllOptionsAreDisplayed()
    {
        Select select = getSelect();
        List<WebElement> options = select.getOptions();

        for (WebElement option : options)
        {
            assertTrue(option.isDisplayed());
        }
    }

    @Test
    public void testFirstOptionIsDisabled()
    {
        Select select = getSelect();
        WebElement firstOption = select.getOptions().getFirst();

        assertFalse(firstOption.isEnabled());
    }

    @Test
    public void testFirstOptionIsDefault()
    {
        Select select = getSelect();
        WebElement firstOption = select.getOptions().getFirst();

        assertTrue(firstOption.isSelected());
    }

    @Test
    public void testChangingSelectedOptionMultipleTimes()
    {
        int repeats = 10;
        Select select = getSelect();

        String expectedOption;

        for (int i = 0; i < repeats; ++i)
        {
            if (i % 2 == 0)
            {
                expectedOption = "Option 1";
                select.selectByIndex(1);
            }
            else
            {
                expectedOption = "Option 2";
                select.selectByIndex(2);
            }

            WebElement selectedOption = select.getFirstSelectedOption();

            assertEquals(expectedOption, selectedOption.getText());
        }
    }
}
