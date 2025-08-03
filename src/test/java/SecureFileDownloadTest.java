import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SecureFileDownloadTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String validCredentialsUrl = "https://admin:admin@the-internet.herokuapp.com/download_secure";
    private final String invalidCredentialsUrl = "https://123:123@the-internet.herokuapp.com/download_secure";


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
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    @Test
    public void testValidCredentialsOpenValidPage()
    {
        webDriver.get(validCredentialsUrl);

        WebElement header = webDriver.findElement(By.tagName("h3"));

        assertTrue(header.isDisplayed());
        assertEquals("Secure File Downloader", header.getText());
    }

    @Test
    public void testInvalidCredentialsShowsNotAuthorized()
    {
        webDriver.get(invalidCredentialsUrl);

        assertThrows(UnhandledAlertException.class, () -> webDriver.findElement(By.tagName("body")));
    }

    @Test
    public void testLinkNumberAndVisibility()
    {
        webDriver.get(validCredentialsUrl);

        List<WebElement> links = webDriver.findElements(By.cssSelector(".example a"));

        assertEquals(45, links.size());

        for (WebElement link : links)
        {
            assertTrue(link.isDisplayed());
        }
    }
}
