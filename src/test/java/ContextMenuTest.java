import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ContextMenuTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/context_menu";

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

    private WebElement getHotspot()
    {
        return webDriver.findElement(By.id("hot-spot"));
    }

    @Test
    public void testContextIsAvailable()
    {
        WebElement hotspot = getHotspot();

        assertNotNull(hotspot);
        assertTrue(hotspot.isDisplayed());
    }

    private Optional<Alert> getAlert()
    {
        try
        {
            Alert alert = webDriver.switchTo().alert();
            return Optional.of(alert);
        }
        catch (NoAlertPresentException e)
        {
            return Optional.empty();
        }
    }

    @Test
    public void testAlertShowsUpOnHotspot()
    {
        WebElement hotspot = getHotspot();

        Actions actions = new Actions(webDriver);
        actions.contextClick(hotspot).perform();

        Optional<Alert> optionalAlert = getAlert();
        assertTrue(optionalAlert.isPresent());

        Alert alert = optionalAlert.get();
        String alertText = alert.getText();

        assertEquals("You selected a context menu", alertText);
        alert.accept();
    }

    @Test
    public void testAlertDoesNotShowUpElsewhere()
    {
        WebElement body = webDriver.findElement(By.tagName("body"));

        Actions actions = new Actions(webDriver);
        actions.moveToElement(body, 0, 0).contextClick().perform();

        Optional<Alert> optionalAlert = getAlert();
        assertTrue(optionalAlert.isEmpty());
    }
}
