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

public class DragAndDropTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/drag_and_drop";

    private final String dragAndDropScript = """
            function triggerDragAndDrop(selectorDrag, selectorDrop) {
              const dragEl = document.querySelector(selectorDrag);
              const dropEl = document.querySelector(selectorDrop);
            
              const dataTransfer = new DataTransfer();
              const dragStart = new DragEvent('dragstart', { dataTransfer });
              dragEl.dispatchEvent(dragStart);
            
              const drop = new DragEvent('drop', { dataTransfer });
              dropEl.dispatchEvent(drop);
            
              const dragEnd = new DragEvent('dragend', { dataTransfer });
              dragEl.dispatchEvent(dragEnd);
            }
            triggerDragAndDrop('#column-a', '#column-b');
            """;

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

    private List<WebElement> getColumns()
    {
        return webDriver.findElements(By.cssSelector(".column"));
    }

    @Test
    public void testColumnNumber()
    {
        List<WebElement> columns = getColumns();

        assertEquals(2, columns.size());
    }

    @Test
    public void testInitialAlign()
    {
        List<WebElement> columns = getColumns();
        WebElement firstColumn = columns.getFirst();
        WebElement secondColumn = columns.getLast();

        assertEquals("A", firstColumn.findElement(By.tagName("header")).getText());
        assertEquals("B", secondColumn.findElement(By.tagName("header")).getText());
    }

    @Test
    public void testDragAndDropMultipleTimes()
    {
        int repeats = 10;

        JavascriptExecutor executor = (JavascriptExecutor) webDriver;

        String firstTextExpected;
        String secondTextExpected;

        List<WebElement> columns;
        WebElement firstColumn;
        WebElement secondColumn;

        for (int i = 0; i < repeats; ++i)
        {
            executor.executeScript(dragAndDropScript);

            if (i % 2 == 0)
            {
                firstTextExpected = "B";
                secondTextExpected = "A";
            }
            else
            {
                firstTextExpected = "A";
                secondTextExpected = "B";
            }

            columns = getColumns();
            firstColumn = columns.getFirst();
            secondColumn = columns.getLast();

            assertEquals(firstTextExpected, firstColumn.findElement(By.tagName("header")).getText());
            assertEquals(secondTextExpected, secondColumn.findElement(By.tagName("header")).getText());
        }
    }
}
