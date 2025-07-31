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

public class ChallengingDOMTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/challenging_dom";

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

    @Test
    public void testButtonsAreDisplayed()
    {
        WebElement blueButton = webDriver.findElement(By.cssSelector(".button"));
        WebElement redButton = webDriver.findElement(By.cssSelector(".alert"));
        WebElement greenButton = webDriver.findElement(By.cssSelector(".success"));

        assertTrue(blueButton.isDisplayed());
        assertTrue(redButton.isDisplayed());
        assertTrue(greenButton.isDisplayed());
    }

    @Test
    public void testTableHeader()
    {
        WebElement tableHeader = webDriver.findElement(By.tagName("tr"));
        List<WebElement> columnHeaders = tableHeader.findElements(By.xpath("./*"));

        assertEquals(7, columnHeaders.size());

        List<String> expectedColumnNames = List.of(
                "Lorem",
                "Ipsum",
                "Dolor",
                "Sit",
                "Amet",
                "Diceret",
                "Action"
        );

        List<String> actualColumnNames = columnHeaders.stream().map(WebElement::getText).toList();

        assertEquals(expectedColumnNames, actualColumnNames);
    }

    @Test
    public void testTableRows()
    {
        WebElement tableBody = webDriver.findElement(By.cssSelector("tbody"));
        List<WebElement> rows = tableBody.findElements(By.xpath("./*"));

        assertEquals(10, rows.size());
    }

    @Test
    public void testTableHasEditLinks()
    {
        List<WebElement> links = webDriver.findElements(By.linkText("edit"));

        assertEquals(10, links.size());
    }

    @Test
    public void testTableHasDeleteLinks()
    {
        List<WebElement> links = webDriver.findElements(By.linkText("delete"));

        assertEquals(10, links.size());
    }
}
