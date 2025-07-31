import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class GeolocationTest
{
    private static FirefoxProfile firefoxProfile;
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/geolocation";

    @BeforeAll
    public static void setupClass()
    {
        WebDriverManager.firefoxdriver().setup();

        firefoxProfile = new FirefoxProfile();
        firefoxProfile.setPreference("geo.prompt.testing", true);
        firefoxProfile.setPreference("geo.prompt.testing.allow", true);
        firefoxProfile.setPreference("geo.provider.testing", true);

        firefoxProfile.setPreference("geo.wifi.uri",
                "data:application/json,{\"location\": {\"lat\": 12.06143, \"lng\": 12.93658}, \"accuracy\": 100.0}");

        firefoxOptions = new FirefoxOptions();
        firefoxOptions.setProfile(firefoxProfile);
        firefoxOptions.addArguments("--headless");
    }

    @BeforeEach
    public void setup()
    {
        webDriver = new FirefoxDriver(firefoxOptions);
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
        webDriver.get(url);
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getButton()
    {
        return webDriver.findElement(By.tagName("button"));
    }

    @Test
    public void testButtonIsDisplayed()
    {
        WebElement button = getButton();

        assertTrue(button.isDisplayed());
    }

    // Geolocation does not work, probably because of snap
    @Test
    @Disabled
    public void testCoordinatesAreCorrect()
    {
        WebElement button = getButton();
        button.click();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("#demo #lat-value")));

        WebElement latitudeElement = webDriver.findElement(By.id("lat-value"));
        WebElement longitudeElement = webDriver.findElement(By.id("long-value"));
        WebElement googleLinkElement = webDriver.findElement(By.id("map-link"));

        assertTrue(latitudeElement.isDisplayed());
        assertTrue(longitudeElement.isDisplayed());
        assertTrue(googleLinkElement.isDisplayed());

        try
        {
            double latitude = Double.parseDouble(latitudeElement.getText());
            double longitude = Double.parseDouble(longitudeElement.getText());

            assertTrue(-90 <= latitude && latitude <= 90);
            assertTrue(-180 <= longitude && longitude <= 180);
        }
        catch (NumberFormatException e)
        {
            fail();
        }
    }
}
