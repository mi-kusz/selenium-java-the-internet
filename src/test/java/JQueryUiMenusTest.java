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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JQueryUiMenusTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private WebDriverWait wait;
    private final String url = "https://the-internet.herokuapp.com/jqueryui/menu";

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
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(5));
        webDriver.get(url);
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getFirstLevelEntry()
    {
        return webDriver.findElement(By.id("ui-id-3"));
    }

    private WebElement getFirstOrderSubMenu()
    {
        return webDriver.findElement(By.cssSelector("#ui-id-3 > ul"));
    }

    private WebElement getSecondOrderSubMenu()
    {
        return webDriver.findElement(By.cssSelector("#ui-id-4 > ul"));
    }

    @Test
    public void testMenuIsDisplayed()
    {
        WebElement menu = webDriver.findElement(By.id("menu"));

        assertTrue(menu.isDisplayed());
    }

    @Test
    public void testFirstEntryIsNotActive()
    {
        WebElement entry = webDriver.findElement(By.id("ui-id-1"));

        assertTrue(entry.isDisplayed());

        String attributeValue = entry.getAttribute("aria-disabled");

        assertEquals("true", attributeValue);
    }

    @Test
    public void testSubMenuIsNotDisplayedInitially()
    {
        WebElement subMenu = getFirstOrderSubMenu();

        assertFalse(subMenu.isDisplayed());
    }

    @Test
    public void testFirstLevelSubMenuShowsUpOnHoverAndDisappearsOnMouseOff()
    {
        WebElement entry = getFirstLevelEntry();
        WebElement subMenu = getFirstOrderSubMenu();

        Actions actions = new Actions(webDriver);
        actions.moveToElement(entry).perform();
        wait.until(ExpectedConditions.visibilityOf(subMenu));

        assertTrue(subMenu.isDisplayed());

        actions.moveToLocation(0, 0).perform();
        wait.until(ExpectedConditions.invisibilityOf(subMenu));

        assertFalse(subMenu.isDisplayed());
    }

    @Test
    public void testFirstLevelSubMenuEntriesAreDisplayed()
    {
        WebElement entry = getFirstLevelEntry();
        WebElement subMenu = getFirstOrderSubMenu();

        new Actions(webDriver)
                .moveToElement(entry)
                .perform();

        List<WebElement> subMenuEntries = subMenu.findElements(By.cssSelector(":scope > li"));

        for (WebElement subMenuEntry : subMenuEntries)
        {
            wait.until(ExpectedConditions.visibilityOf(subMenuEntry));
            assertTrue(subMenuEntry.isDisplayed());
        }
    }

    @Test
    public void testSecondOrderSubMenuShowsUpOnHoverAndDisappearsOnMouseOff()
    {
        WebElement firstEntry = getFirstLevelEntry();
        WebElement firstOrderSubMenu = getFirstOrderSubMenu();
        WebElement secondEntry = firstOrderSubMenu.findElement(By.tagName("li"));
        WebElement secondOrderSubMenu = getSecondOrderSubMenu();

        Actions actions = new Actions(webDriver);

        actions.moveToElement(firstEntry).perform();
        wait.until(ExpectedConditions.visibilityOf(firstOrderSubMenu));

        actions.moveToElement(secondEntry).perform();
        wait.until(ExpectedConditions.visibilityOf(secondOrderSubMenu));

        assertTrue(secondOrderSubMenu.isDisplayed());

        actions.moveToLocation(0, 0).perform();
        wait.until(ExpectedConditions.invisibilityOf(secondOrderSubMenu));

        assertFalse(secondOrderSubMenu.isDisplayed());
    }
}
