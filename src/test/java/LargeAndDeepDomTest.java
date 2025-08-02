import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LargeAndDeepDomTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/large";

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

    @Test
    public void testAccessToNoSiblingElement()
    {
        WebElement element = webDriver.findElement(By.id("no-siblings"));

        assertTrue(element.isDisplayed());
    }

    @Test
    public void testAccessToDeepSiblingElements()
    {
        WebElement element = webDriver.findElement(By.id("sibling-50.1"));

        assertTrue(element.isDisplayed());

        List<WebElement> children = element.findElements(By.tagName("div"));

        assertEquals(2, children.size());

        for (WebElement child : children)
        {
            assertTrue(child.isDisplayed());
        }
    }

    @Test
    public void testTableSizeAndCellsContent()
    {
        final int size = 50;
        WebElement table = webDriver.findElement(By.tagName("table"));
        assertTrue(table.isDisplayed());

        List<WebElement> rows = table.findElements(By.cssSelector(":scope > tbody > tr"));
        assertEquals(size, rows.size());

        for (int rowNumber = 0; rowNumber < size; ++rowNumber)
        {
            List<WebElement> columns = rows.get(rowNumber).findElements(By.tagName("td"));
            assertEquals(size, columns.size());

            for (int colNumber = 0; colNumber < size; ++colNumber)
            {
                WebElement cell = columns.get(colNumber);

                String expectedText = (rowNumber + 1) + "." + (colNumber + 1);

                assertEquals(expectedText, cell.getText());
            }
        }
    }
}
