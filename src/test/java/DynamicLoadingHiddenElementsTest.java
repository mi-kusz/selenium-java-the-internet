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

public class DynamicLoadingHiddenElementsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/dynamic_loading/1";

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

    private WebElement getButton()
    {
        return webDriver.findElement(By.tagName("button"));
    }

    private WebElement getTextBlock()
    {
        return webDriver.findElement(By.id("finish"));
    }

    @Test
    public void testButtonIsDisplayedAndTextIsInvisible()
    {
        WebElement button = getButton();
        WebElement textBlock = getTextBlock();

        assertTrue(button.isDisplayed());
        assertFalse(textBlock.isDisplayed());
    }

    @Test
    public void testTextBecomesDisplayedAndButtonDisappears()
    {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));

        WebElement button = getButton();
        WebElement textBlock = getTextBlock();
        button.click();

        wait.until(ExpectedConditions.visibilityOf(textBlock));

        assertFalse(button.isDisplayed());
        assertTrue(textBlock.isDisplayed());
    }
}
