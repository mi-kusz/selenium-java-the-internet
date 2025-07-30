import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileDownloadTest
{
    private static FirefoxOptions firefoxOptions;
    private static final Path downloadPath = Paths.get("tmp", "selenium");
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/download";

    @BeforeAll
    public static void setupClass() throws IOException
    {
        WebDriverManager.firefoxdriver().setup();

        firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--headless");

        Files.createDirectories(downloadPath);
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

    @AfterAll
    public static void fileSystemCleanup() throws IOException
    {
        deleteFolderRecursively();
    }

    private static void deleteFolderRecursively() throws IOException
    {
        if (Files.exists(downloadPath))
        {
            Files.walk(downloadPath)
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try
                        {
                            Files.delete(path);
                        }
                        catch (IOException ignored)
                        {

                        }
                    });
        }
    }

    private List<WebElement> getLinks()
    {
        return webDriver.findElements(By.cssSelector("#content .example a"));
    }

    // Does not work, dynamic number of links
    @Test
    @Disabled
    public void testLinkNumber()
    {
        List<WebElement> links = getLinks();

        assertEquals(84, links.size());
    }

    @Test
    public void testLinksAreDisplayed()
    {
        List<WebElement> links = getLinks();

        for (WebElement link : links)
        {
            assertTrue(link.isDisplayed());
        }
    }

    // Problems with Firefox download directory, because of snap
    @Test
    @Disabled
    public void testFilesDownload() throws InterruptedException
    {
        List<WebElement> links = getLinks().subList(0, 2);

        for (WebElement link : links)
        {
            link.click();
        }

        Thread.sleep(Duration.ofSeconds(10));

        for (WebElement link : links)
        {
            String name = link.getText();

            Path filePath = downloadPath.resolve(name);

            assertTrue(Files.exists(filePath));
        }
    }
}
