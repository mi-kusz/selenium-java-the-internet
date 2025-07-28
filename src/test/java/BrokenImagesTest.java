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

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BrokenImagesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/broken_images";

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

    private List<WebElement> getImages()
    {
        return webDriver.findElements(By.cssSelector(".example img"));
    }

    @Test
    public void testImageCount()
    {
        List<WebElement> images = getImages();

        assertEquals(3, images.size());
    }

    @Test
    public void testImagesHaveSrcAttribute()
    {
        List<WebElement> images = getImages();

        for (WebElement image : images)
        {
            String src = image.getAttribute("src");

            assertNotNull(src);
            assertFalse(src.isBlank());
        }
    }

    @Test
    public void testImagesAreDisplayed()
    {
        List<WebElement> images = getImages();

        for (WebElement image : images)
        {
            assertTrue(image.isDisplayed());
        }
    }

    @Test
    public void testBrokenImagesDetection()
    {
        List<WebElement> images = getImages();

        String script = "return arguments[0].complete && arguments[0].naturalWidth > 0;";

        int correctCount = 0;

        for (WebElement image : images)
        {
            Boolean imageLoaded = (Boolean) ((JavascriptExecutor) webDriver).executeScript(script, image);

            if (imageLoaded != null && imageLoaded)
            {
                ++correctCount;
            }
        }

        assertEquals(1, correctCount);
    }
}
