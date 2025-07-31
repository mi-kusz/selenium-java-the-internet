import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FloatingMenuTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/floating_menu#home";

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

    private List<WebElement> getMenuEntries()
    {
        return webDriver.findElements(By.cssSelector("#menu a"));
    }

    @Test
    public void testMenuEntriesNumber()
    {
        List<WebElement> entries = getMenuEntries();

        assertEquals(4, entries.size());
    }

    @Test
    public void testEntriesAreInitiallyDisplayed()
    {
        List<WebElement> entries = getMenuEntries();

        for (WebElement entry : entries)
        {
            assertTrue(entry.isDisplayed());
        }
    }

    @Test
    public void testEntriesAreDisplayedAfterScrollDown()
    {
        String script = "window.scrollBy(0, document.body.scrollHeight);";
        JavascriptExecutor js = (JavascriptExecutor) webDriver;

        List<WebElement> entries = getMenuEntries();

        js.executeScript(script);

        for (WebElement entry : entries)
        {
            assertTrue(entry.isDisplayed());
        }
    }
}
