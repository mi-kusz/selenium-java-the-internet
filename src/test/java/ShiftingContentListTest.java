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

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShiftingContentListTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/shifting_content/list";

    private Set<String> validRecords = Set.of(
            "Et numquam et aliquam.",
            "Sed deleniti blanditiis odio laudantium.",
            "Nesciunt autem eum odit fuga tempora deleniti.",
            "Vel aliquid dolores veniam enim nesciunt libero quaerat.",
            "Important Information You're Looking For"
    );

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

    private List<String> getRecords()
    {
        String text = webDriver.findElement(By.cssSelector("div.row div.large-6")).getText();
        String[] records = text.split("\n");

        return Stream.of(records)
                .filter(record -> !record.trim().isEmpty())
                .toList();
    }

    @Test
    public void testRecordCount()
    {
        List<String> records = getRecords();

        assertEquals(5, records.size());
    }

    @Test
    public void testRecordsAreValid()
    {
        List<String> records = getRecords();

        for (String record : records)
        {
            assertTrue(validRecords.contains(record));
        }
    }
}
