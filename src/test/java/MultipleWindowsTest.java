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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultipleWindowsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/windows";

    private String originalWindow;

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
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
        webDriver.get(url);
        originalWindow = webDriver.getWindowHandle();
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getLink()
    {
        return webDriver.findElement(By.cssSelector("#content a"));
    }

    @Test
    public void testLinkText()
    {
        WebElement link = getLink();

        assertEquals("Click Here", link.getText());
    }

    @Test
    public void testLinkOpensExactlyOneNewWindow()
    {
        WebElement link = getLink();
        link.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        assertEquals(2, webDriver.getWindowHandles().size());
    }

    @Test
    public void testNewWindowContent()
    {
        WebElement link = getLink();
        link.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> handles = webDriver.getWindowHandles();

        for (String handle : handles)
        {
            if (!handle.equals(originalWindow))
            {
                webDriver.switchTo().window(handle);
                break;
            }
        }

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h3")));
        WebElement header = webDriver.findElement(By.tagName("h3"));

        assertEquals("New Window", header.getText());
    }

    @Test
    public void testOpenNewWindowAndComeBack()
    {
        WebElement link = getLink();
        link.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> handles = webDriver.getWindowHandles();

        for (String handle : handles)
        {
            if (!handle.equals(originalWindow))
            {
                webDriver.switchTo().window(handle);
                break;
            }
        }

        webDriver.close();
        webDriver.switchTo().window(originalWindow);

        assertEquals("The Internet", webDriver.getTitle());
        assertEquals(1, webDriver.getWindowHandles().size());
    }
}
