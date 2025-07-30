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
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DisappearingElementsTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/disappearing_elements";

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

    private List<WebElement> getLinks()
    {
        return webDriver.findElements(By.cssSelector("li a"));
    }

    @Test
    public void testLinkNumber()
    {
        List<WebElement> links = getLinks();

        assertTrue(Set.of(4, 5).contains(links.size()));
    }

    @Test
    public void testAlwaysPresentLinks()
    {
        List<WebElement> links = getLinks();

        List<String> expectedNames = List.of(
                "Home",
                "About",
                "Contact Us",
                "Portfolio"
        );

        List<String> actualNames = links.stream().map(WebElement::getText).toList();

        for (String name : expectedNames)
        {
            assertTrue(actualNames.contains(name));
        }
    }

    @Test
    public void testLinksLoadOr404()
    {
        for (int i = 0; i < 4; ++i)
        {
            List<WebElement> links = getLinks();

            WebElement link = links.get(i);
            String linkText = link.getText();

            link.click();

            WebElement header = webDriver.findElement(By.tagName("h1"));
            String headerText = header.getText();

            if (linkText.equals("Home"))
            {
                assertEquals("Welcome to the-internet", headerText);
            }
            else
            {
                assertEquals("Not Found", headerText);
            }

            webDriver.navigate().back();
        }
    }
}
