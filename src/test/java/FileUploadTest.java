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

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileUploadTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/upload";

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

    private WebElement getUploadField()
    {
        return webDriver.findElement(By.id("file-upload"));
    }

    private WebElement getButton()
    {
        return webDriver.findElement(By.id("file-submit"));
    }

    private WebElement getDragAndDropField()
    {
        return webDriver.findElement(By.id("drag-drop-upload"));
    }

    @Test
    public void testElementsAreDisplayed()
    {
        WebElement uploadField = getUploadField();
        WebElement button = getButton();
        WebElement dragAndDropField = getDragAndDropField();

        assertTrue(uploadField.isDisplayed());
        assertTrue(button.isDisplayed());
        assertTrue(dragAndDropField.isDisplayed());
    }

    @Test
    public void testUploadWithoutSendingAFile()
    {
        WebElement button = getButton();
        button.click();

        WebElement header = webDriver.findElement(By.tagName("h1"));

        assertEquals("Internal Server Error", header.getText());
    }

    @Test
    public void testUploadAFileViaUploadField()
    {
        WebElement uploadField = getUploadField();
        WebElement button = getButton();

        Path filePath = Paths.get("src/test/resources/test_file.txt");

        uploadField.sendKeys(filePath.toAbsolutePath().toString());
        button.click();

        WebElement filesList = webDriver.findElement(By.id("uploaded-files"));

        assertEquals("test_file.txt", filesList.getText());
    }
}
