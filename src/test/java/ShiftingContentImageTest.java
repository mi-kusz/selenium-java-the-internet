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

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShiftingContentImageTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/shifting_content/image";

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

    private WebElement getImage()
    {
        return webDriver.findElement(By.className("shift"));
    }

    @Test
    public void testImageIsDisplayed()
    {
        WebElement image = getImage();

        assertTrue(image.isDisplayed());
    }

    @Test
    public void testImageIsInsideDiv()
    {
        WebElement div = webDriver.findElement(By.className("example"));
        WebElement image = getImage();

        int divTopLeftX = div.getLocation().getX();
        int divTopLeftY = div.getLocation().getY();
        int divBottomRightX = divTopLeftX + div.getSize().getWidth();
        int divBottomRightY = divTopLeftY + div.getSize().getHeight();

        int imageTopLeftX = image.getLocation().getX();
        int imageTopLeftY = image.getLocation().getY();
        int imageBottomRightX = imageTopLeftX + image.getSize().getWidth();
        int imageBottomRightY = imageTopLeftY + image.getSize().getHeight();

        assertTrue(divTopLeftX <= imageTopLeftX);
        assertTrue(divTopLeftY <= imageTopLeftY);
        assertTrue(imageBottomRightX <= divBottomRightX);
        assertTrue(imageBottomRightY <= divBottomRightY);
    }
}
