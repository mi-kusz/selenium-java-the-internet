import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AbTest
{
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/abtest";

    @BeforeAll
    public static void setupClass()
    {
        WebDriverManager.firefoxdriver().setup();
    }

    @BeforeEach
    public void setup()
    {
        webDriver = new FirefoxDriver();
        webDriver.get(url);
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    @Test
    public void testTitle()
    {
        String title = webDriver.getTitle();

        assertEquals("The Internet", title);
    }

    @Test
    public void testHeader()
    {
        WebElement header = webDriver.findElement(By.tagName("h3"));
        String headerText = header.getText();

        assertEquals("A/B Test Variation 1", headerText);
    }
}
