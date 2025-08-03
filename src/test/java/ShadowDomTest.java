import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShadowDomTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private JavascriptExecutor javascriptExecutor;
    private final String url = "https://the-internet.herokuapp.com/shadowdom";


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
        javascriptExecutor = (JavascriptExecutor) webDriver;
        webDriver.get(url);
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getShadowHost(int index)
    {
        return webDriver.findElements(By.tagName("my-paragraph")).get(index);
    }

    @Test
    public void testFirstShadowHostLightContent()
    {
        WebElement shadowHost = getShadowHost(0);

        WebElement span = shadowHost.findElement(By.tagName("span"));

        assertTrue(span.isDisplayed());
        assertEquals("Let's have some different text!", span.getText());
    }

    @Test
    public void testSecondShadowHostLightContent()
    {
        SearchContext shadowRoot = getShadowHost(1);

        List<WebElement> listElements = shadowRoot.findElements(By.cssSelector("li"));

        for (WebElement element : listElements)
        {
            assertTrue(element.isDisplayed());
        }

        assertEquals("Let's have some different text!", listElements.getFirst().getText());
        assertEquals("In a list!", listElements.get(1).getText());
    }

    @Test
    public void testFirstShadowDomContent()
    {
        SearchContext shadowRoot = getShadowHost(0).getShadowRoot();

        WebElement spanElement = shadowRoot.findElement(By.name("my-text"));

        assertTrue(spanElement.isDisplayed());
        assertEquals("My default text", spanElement.getText());
    }

    @Test
    public void testSecondShadowDomContent()
    {
        SearchContext shadowRoot = getShadowHost(1).getShadowRoot();

        WebElement spanElement = shadowRoot.findElement(By.name("my-text"));

        assertTrue(spanElement.isDisplayed());
        assertEquals("My default text", spanElement.getText());
    }
}
