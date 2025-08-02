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
import org.openqa.selenium.interactions.Actions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HoversTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/hovers";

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

    private List<WebElement> getFigures()
    {
        return webDriver.findElements(By.className("figure"));
    }

    private WebElement getImage(WebElement figure)
    {
        return figure.findElement(By.tagName("img"));
    }

    private WebElement getCaption(WebElement figure)
    {
        return figure.findElement(By.className("figcaption"));
    }

    @Test
    public void testFiguresNumber()
    {
        List<WebElement> figures = getFigures();

        assertEquals(3, figures.size());
    }

    @Test
    public void testImagesAreDisplayedInitially()
    {
        List<WebElement> figures = getFigures();

        List<WebElement> images = figures.stream().map(this::getImage).toList();

        for (WebElement image : images)
        {
            assertTrue(image.isDisplayed());
        }
    }

    @Test
    public void testCaptionsAreInvisibleInitially()
    {
        List<WebElement> figures = getFigures();

        List<WebElement> captions = figures.stream().map(this::getCaption).toList();

        for (WebElement caption : captions)
        {
            assertFalse(caption.isDisplayed());
        }
    }

    @Test
    public void testCorrectCaptionShowsUpOnHoverAndDisappearsOnMouseOut()
    {
        Actions actions = new Actions(webDriver);

        List<WebElement> figures = getFigures();
        WebElement firstFigure = figures.getFirst();
        WebElement firstCaption = getCaption(firstFigure);
        List<WebElement> otherFigures = figures.subList(1, figures.size());

        actions.moveToElement(firstFigure).perform();

        assertTrue(firstCaption.isDisplayed());

        for (WebElement otherFigure : otherFigures)
        {
            assertFalse(getCaption(otherFigure).isDisplayed());
        }

        actions.moveToLocation(0, 0).perform();

        assertFalse(firstCaption.isDisplayed());
    }
}
