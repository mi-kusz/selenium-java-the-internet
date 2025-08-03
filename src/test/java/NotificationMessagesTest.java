import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NotificationMessagesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/notification_message_rendered";

    private final Set<String> validNotifications = Set.of(
            "Action successful",
            "Action unsuccessful, please try again"
    );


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
        return webDriver.findElement(By.cssSelector(".example a"));
    }

    private WebElement getFlash()
    {
        return webDriver.findElement(By.id("flash"));
    }

    @Test
    public void testLinkIsDisplayed()
    {
        WebElement link = getLink();

        assertTrue(link.isDisplayed());
    }

    @Test
    public void testFlashIsNotPresentInitially()
    {
        assertThrows(NoSuchElementException.class, this::getFlash);
    }

    @Test
    public void testFlashIsDisplayedAfterClickingLink()
    {
        WebElement link = getLink();
        link.click();

        WebElement flash = getFlash();

        assertTrue(flash.isDisplayed());
    }

    // Website contains a typo: "unsuccesful"
    @Test
    public void testFlashContainsValidText()
    {
        int repeats = 10;
        WebElement link;
        WebElement flash;

        for (int i = 0; i < repeats; ++i)
        {
            link = getLink();
            link.click();

            flash = getFlash();
            String flashText = flash.getText();
            flashText = flashText.substring(0, flashText.length() - 1).trim();

            assertTrue(validNotifications.contains(flashText));
        }
    }

    @Test
    public void testXButtonClosesFlash()
    {
        WebElement link = getLink();
        link.click();

        WebElement flash = getFlash();

        WebElement close = flash.findElement(By.cssSelector("a.close"));
        close.click();
        wait.until(ExpectedConditions.invisibilityOf(flash));

        assertThrows(NoSuchElementException.class, this::getFlash);
    }
}
