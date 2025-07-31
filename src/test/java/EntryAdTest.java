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

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EntryAdTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/entry_ad";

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
        return webDriver.findElement(By.id("modal"));
    }

    private WebElement getCloseButton()
    {
        return webDriver.findElement(By.cssSelector(".modal-footer p"));
    }

    @Test
    public void testModalIsNotImmediateDisplayed()
    {
        WebElement modal = getModal();

        assertFalse(modal.isDisplayed());
    }

    @Test
    public void testModalShowsUpAfterMoment()
    {
        WebElement modal = getModal();
        WebElement button = getCloseButton();

        wait.until(ExpectedConditions.visibilityOf(modal));

        assertTrue(modal.isDisplayed());
        assertTrue(button.isDisplayed());
    }

    @Test
    public void testModalDisappearsOnClick()
    {
        WebElement modal = getModal();
        WebElement button = getCloseButton();

        wait.until(ExpectedConditions.visibilityOf(modal));

        button.click();

        assertFalse(modal.isDisplayed());
    }
}
