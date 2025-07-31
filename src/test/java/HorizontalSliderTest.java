import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;

import static org.junit.jupiter.api.Assertions.*;

public class HorizontalSliderTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/horizontal_slider";

    WebElement slider;
    WebElement valueElement;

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

        slider = getSlider();
        valueElement = getValueElement();
    }

    @AfterEach
    public void teardown()
    {
        webDriver.quit();
    }

    private WebElement getSlider()
    {
        return webDriver.findElement(By.tagName("input"));
    }

    private WebElement getValueElement()
    {
        return webDriver.findElement(By.id("range"));
    }

    private void setMaximumValue()
    {
        for (int i = 0; i < 10; ++i)
        {
            slider.sendKeys(Keys.ARROW_RIGHT);
        }
    }

    @Test
    public void testInitialValue()
    {
        assertTrue(slider.isDisplayed());
        assertTrue(valueElement.isDisplayed());

        assertEquals("0", valueElement.getText());
    }

    @Test
    public void testValueIncrease()
    {
        double currentValue = 0;
        double readValue = -1;

        while (currentValue <= 5)
        {
            try
            {
                readValue = Double.parseDouble(valueElement.getText());
            }
            catch (NumberFormatException e)
            {
                fail();
            }

            assertEquals(currentValue, readValue, 0.001);

            slider.sendKeys(Keys.ARROW_RIGHT);
            currentValue += 0.5;
        }
    }

    @Test
    public void testValueDecrease()
    {
        setMaximumValue();

        double currentValue = 5;
        double readValue = -1;

        while (currentValue >= 0)
        {
            try
            {
                readValue = Double.parseDouble(valueElement.getText());
            }
            catch (NumberFormatException e)
            {
                fail();
            }

            assertEquals(currentValue, readValue, 0.001);

            slider.sendKeys(Keys.ARROW_LEFT);
            currentValue -= 0.5;
        }
    }

    @Test
    public void testLowerLimit()
    {
        slider.sendKeys(Keys.ARROW_LEFT);

        assertEquals("0", valueElement.getText());
    }

    @Test
    public void testUpperLimit()
    {
        setMaximumValue();

        slider.sendKeys(Keys.ARROW_RIGHT);

        assertEquals("5", valueElement.getText());
    }

    @Test
    public void testMouseDragIncrease()
    {
        int width = slider.getSize().width;

        Actions actions = new Actions(webDriver);
        actions.moveToElement(slider, -width / 2, 0).clickAndHold(slider).moveToElement(slider, width / 2, 0).release().perform();

        assertEquals("5", valueElement.getText());
    }

    @Test
    public void testMouseDragDecrease()
    {
        int width = slider.getSize().width;

        Actions actions = new Actions(webDriver);
        actions.moveToElement(slider, width / 2, 0).clickAndHold(slider).moveToElement(slider, - width / 2, 0).release().perform();

        assertEquals("0", valueElement.getText());
    }
}
