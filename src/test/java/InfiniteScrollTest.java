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
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InfiniteScrollTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private JavascriptExecutor javascriptExecutor;
    private final String url = "https://the-internet.herokuapp.com/infinite_scroll";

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
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(1));
        javascriptExecutor = (JavascriptExecutor) webDriver;
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private void scrollDown() throws InterruptedException
    {
        javascriptExecutor.executeScript("window.scrollBy(0, document.body.scrollHeight);");
        Thread.sleep(1000);
    }

    private List<WebElement> getParagraphs()
    {
        return webDriver.findElements(By.className("jscroll-added"));
    }

    @Test
    public void testInitialNumberOfParagraphs()
    {
        List<WebElement> paragraphs = getParagraphs();

        assertEquals(1, paragraphs.size());
    }

    @Test
    public void testLoadNewParagraph() throws InterruptedException
    {
        scrollDown();

        int expectedParagraphCount = 2;

        int paragraphCount = getParagraphs().size();

        assertEquals(expectedParagraphCount, paragraphCount);
    }

    //I don't know why wait.until doesn't work and Thread.sleep does
    @Test
    public void testLoadParagraphMultipleTimes() throws InterruptedException
    {
        int repeats = 10;
        int currentParagraphCount = getParagraphs().size();

        for (int i = 0; i < repeats; ++i)
        {
            final int expectedCount = currentParagraphCount + 1;

            scrollDown();
            //wait.until(driver -> getParagraphs().size() == expectedCount);

            currentParagraphCount = getParagraphs().size();

            assertEquals(expectedCount, currentParagraphCount);
        }
    }
}
