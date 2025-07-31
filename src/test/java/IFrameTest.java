import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IFrameTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/iframe";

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

    private WebElement getIFrame()
    {
        return webDriver.findElement(By.tagName("iframe"));
    }

    private WebElement getContentElement()
    {
        return webDriver.findElement(By.tagName("body"));
    }

    @Test
    public void testIFrameExists()
    {
        assertDoesNotThrow(this::getIFrame);
    }

    @Test
    public void testIFrameContentInitialText()
    {
        WebElement iFrame = getIFrame();
        webDriver.switchTo().frame(iFrame);

        WebElement content = getContentElement();

        assertEquals("Your content goes here.", content.getText());
    }

    // Tiny-MCE is in read-only mode
    @Test
    @Disabled
    public void testIFrameContentChanging()
    {
        WebElement iFrame = getIFrame();
        webDriver.switchTo().frame(iFrame);

        WebElement content = getContentElement();
        content.clear();
        content.sendKeys("Example text");

        assertEquals("Example text", content.getText());
    }
}
