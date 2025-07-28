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

public class BasicAuthTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String urlValidAuth = "https://admin:admin@the-internet.herokuapp.com/basic_auth";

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
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    @Test
    public void testValidAuth()
    {
        webDriver.get(urlValidAuth);

        WebElement paragraph = webDriver.findElement(By.tagName("p"));
        String text = paragraph.getText();

        assertEquals("Congratulations! You must have the proper credentials.", text);
    }
}
