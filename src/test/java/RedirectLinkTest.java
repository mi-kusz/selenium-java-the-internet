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
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RedirectLinkTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/redirector";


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
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getLink()
    {
        return webDriver.findElement(By.id("redirect"));
    }

    @Test
    public void testLinkIsDisplayed()
    {
        WebElement link = getLink();

        assertTrue(link.isDisplayed());
    }

    @Test
    public void testLinkRedirectsToAnotherPage()
    {
        WebElement link = getLink();
        link.click();

        wait.until(driver -> !driver.getCurrentUrl().equals(url));

        String currentUrl = webDriver.getCurrentUrl();

        assertEquals("https://the-internet.herokuapp.com/status_codes", currentUrl);

        WebElement header = webDriver.findElement(By.tagName("h3"));

        assertEquals("Status Codes", header.getText());
    }
}
