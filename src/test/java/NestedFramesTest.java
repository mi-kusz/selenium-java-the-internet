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

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NestedFramesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/nested_frames";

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

    private WebElement getBody()
    {
        return webDriver.findElement(By.tagName("body"));
    }

    @Test
    public void testTopLeftFrameText()
    {
        webDriver.switchTo().frame("frame-top");
        webDriver.switchTo().frame("frame-left");

        WebElement body = getBody();

        assertEquals("LEFT", body.getText());
    }

    @Test
    public void testTopMiddleFrameText()
    {
        webDriver.switchTo().frame("frame-top");
        webDriver.switchTo().frame("frame-middle");

        WebElement body = getBody();

        assertEquals("MIDDLE", body.getText());
    }

    @Test
    public void testTopRightFrameText()
    {
        webDriver.switchTo().frame("frame-top");
        webDriver.switchTo().frame("frame-right");

        WebElement body = getBody();

        assertEquals("RIGHT", body.getText());
    }

    @Test
    public void testBottomFrameText()
    {
        webDriver.switchTo().frame("frame-bottom");

        WebElement body = getBody();

        assertEquals("BOTTOM", body.getText());
    }
}
