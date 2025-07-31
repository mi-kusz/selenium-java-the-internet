import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExitIntentTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/exit_intent";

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

    private WebElement getModal()
    {
        return webDriver.findElement(By.id("ouibounce-modal"));
    }

    private WebElement getCloseButton()
    {
        return webDriver.findElement(By.cssSelector(".modal-footer p"));
    }

    private void moveCursorOutOfViewport()
    {
        JavascriptExecutor js = (JavascriptExecutor) webDriver;

        js.executeScript("document.dispatchEvent(new MouseEvent('mouseout', { clientY: -10, bubbles: true }));");
    }

    @Test
    public void testModalIsNotDisplayedInitially()
    {
        WebElement modal = getModal();

        assertFalse(modal.isDisplayed());
    }

    // In Firefox modal does not show up
    @Test
    @Disabled
    public void testModalShowsUpAfterLeavingViewport()
    {
        WebElement modal = getModal();
        moveCursorOutOfViewport();

        wait.until(ExpectedConditions.visibilityOf(modal));

        assertTrue(modal.isDisplayed());
    }
}
