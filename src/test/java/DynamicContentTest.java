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

public class DynamicContentTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/dynamic_content";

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

    private List<WebElement> getRows()
    {
        return webDriver.findElements(By.cssSelector("#content > .row"));
    }

    @Test
    public void testRowNumber()
    {
        List<WebElement> rows = getRows();

        assertEquals(3, rows.size());
    }

    @Test
    public void testAllRowsAreDisplayed()
    {
        List<WebElement> rows = getRows();

        for (WebElement row : rows)
        {
            assertTrue(row.isDisplayed());
        }
    }

    private String getRowText(WebElement row)
    {
        return row.findElement(By.cssSelector(".large-10.columns")).getText();
    }

    @Test
    public void testRowConsistsOfImageAndText()
    {
        List<WebElement> rows = getRows();

        for (WebElement row : rows)
        {
            WebElement image = row.findElement(By.tagName("img"));
            String text = getRowText(row);

            String srcAttribute = image.getAttribute("src");

            assertNotNull(srcAttribute);
            assertFalse(srcAttribute.isBlank());

            assertFalse(text.isBlank());
        }
    }

    @Test
    public void testContentIsDynamic()
    {
        List<String> firstRunRows = getRows()
                .stream()
                .map(this::getRowText)
                .toList();

        webDriver.navigate().refresh();

        List<String> secondRunRows = getRows()
                .stream()
                .map(this::getRowText)
                .toList();

        assertNotEquals(firstRunRows, secondRunRows);
    }
}
