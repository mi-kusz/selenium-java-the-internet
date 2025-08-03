import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ShiftingContentMenuElementTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/shifting_content/menu";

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

    private List<WebElement> getMenuElements()
    {
        return webDriver.findElements(By.cssSelector("ul li"));
    }

    @Test
    public void testMenuElementsCount()
    {
        List<WebElement> elements = getMenuElements();

        assertEquals(5, elements.size());
    }

    @Test
    public void testMenuElementsAreDisplayed()
    {
        List<WebElement> elements = getMenuElements();

        for (WebElement element : elements)
        {
            assertTrue(element.isDisplayed());
        }
    }

    @Test
    public void testMenuElementsDoNotOverlap()
    {
        List<WebElement> elements = getMenuElements();

        for (int i = 1; i < elements.size(); ++i)
        {
            WebElement previous = elements.get(i - 1);
            WebElement current = elements.get(i);

            int previousElementEndX = previous.getLocation().getX() + previous.getSize().getWidth();
            int currentElementStartX = current.getLocation().getX();

            assertTrue(previousElementEndX <= currentElementStartX);
        }
    }
}
