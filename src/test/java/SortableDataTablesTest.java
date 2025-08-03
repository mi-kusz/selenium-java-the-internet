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

public class SortableDataTablesTest
{
    private static FirefoxOptions firefoxOptions;
    private WebDriver webDriver;
    private final String url = "https://the-internet.herokuapp.com/tables";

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

    private boolean isNaturalSortedString(List<String> values)
    {
        for (int i = 1; i < values.size(); ++i)
        {
            String previous = values.get(i - 1);
            String current = values.get(i);

            if (!(previous.compareTo(current) <= 0))
            {
                return false;
            }
        }

        return true;
    }

    private boolean isNaturalSortedDouble(List<Double> values)
    {
        for (int i = 1; i < values.size(); ++i)
        {
            double previous = values.get(i - 1);
            double current = values.get(i);

            if (previous > current)
            {
                return false;
            }
        }

        return true;
    }

    private boolean isReverseSortedString(List<String> values)
    {
        return isNaturalSortedString(values.reversed());
    }

    private boolean isReverseSortedDouble(List<Double> values)
    {
        return isNaturalSortedDouble(values.reversed());
    }

    private WebElement getFirstTable()
    {
        return webDriver.findElement(By.id("table1"));
    }

    private List<WebElement> getColumnHeaders(WebElement table)
    {
        List<WebElement> columnHeaders = table.findElements(By.cssSelector("thead tr th span"));
        return columnHeaders.subList(0, columnHeaders.size() - 1); // Without last column
    }

    private List<String> getValues(WebElement table, int columnIndex)
    {
        String selector = "tbody tr > td:nth-child(" + (columnIndex + 1) + ")";
        return table.findElements(By.cssSelector(selector)).stream().map(WebElement::getText).toList();
    }

    private List<Double> convertToDoubleList(List<String> values)
    {
        return values.stream()
                .map(text -> text.substring(1))
                .map(Double::parseDouble)
                .toList();
    }

    @Test
    public void testRowsAreDisplayed()
    {
        WebElement firstTable = getFirstTable();
        List<WebElement> rows = firstTable.findElements(By.tagName("tr"));

        for (WebElement row : rows)
        {
            assertTrue(row.isDisplayed());
        }
    }

    @Test
    public void testNaturalSortingByColumnsInFirstTable()
    {
        WebElement firstTable = getFirstTable();
        List<WebElement> columnHeaders = getColumnHeaders(firstTable);

        for (int i = 0; i < columnHeaders.size(); ++i)
        {
            WebElement header = columnHeaders.get(i);
            header.click();

            List<String> values = getValues(firstTable, i);

            if (header.getText().equals("Due"))
            {
                List<Double> doubleValues = convertToDoubleList(values);

                assertTrue(isNaturalSortedDouble(doubleValues));
            }
            else
            {
                assertTrue(isNaturalSortedString(values));
            }
        }
    }

    @Test
    public void testReverseSortingByColumnsInFirstTable()
    {
        WebElement firstTable = getFirstTable();
        List<WebElement> columnHeaders = getColumnHeaders(firstTable);

        for (int i = 0; i < columnHeaders.size(); ++i)
        {
            WebElement header = columnHeaders.get(i);
            header.click();
            header.click();

            List<String> values = getValues(firstTable, i);

            if (header.getText().equals("Due"))
            {
                List<Double> doubleValues = convertToDoubleList(values);

                assertTrue(isReverseSortedDouble(doubleValues));
            }
            else
            {
                assertTrue(isReverseSortedString(values));
            }
        }
    }

    private WebElement getSecondTable()
    {
        return webDriver.findElement(By.id("table2"));
    }

    private List<String> getClassNames()
    {
        return List.of(
                "last-name",
                "first-name",
                "email",
                "due",
                "web-site"
        );
    }

    private List<String> getValues(WebElement table, String className)
    {
        String selector = "tbody tr > td." + className;
        return table.findElements(By.cssSelector(selector)).stream().map(WebElement::getText).toList();
    }

    @Test
    public void testNaturalSortingByColumnsInSecondTable()
    {
        WebElement secondTable = getSecondTable();
        List<WebElement> columnHeaders = getColumnHeaders(secondTable);
        List<String> classNames = getClassNames();

        for (int i = 0; i < columnHeaders.size(); ++i)
        {
            WebElement header = columnHeaders.get(i);
            header.click();

            String className = classNames.get(i);

            List<String> values = getValues(secondTable, className);

            if (header.getText().equals("Due"))
            {
                List<Double> doubleValues = convertToDoubleList(values);

                assertTrue(isNaturalSortedDouble(doubleValues));
            }
            else
            {
                assertTrue(isNaturalSortedString(values));
            }
        }
    }

    @Test
    public void testReverseSortingByColumnsInSecondTable()
    {
        WebElement secondTable = getSecondTable();
        List<WebElement> columnHeaders = getColumnHeaders(secondTable);
        List<String> classNames = getClassNames();

        for (int i = 0; i < columnHeaders.size(); ++i)
        {
            WebElement header = columnHeaders.get(i);
            header.click();
            header.click();

            String className = classNames.get(i);

            List<String> values = getValues(secondTable, className);

            if (header.getText().equals("Due"))
            {
                List<Double> doubleValues = convertToDoubleList(values);

                assertTrue(isReverseSortedDouble(doubleValues));
            }
            else
            {
                assertTrue(isReverseSortedString(values));
            }
        }
    }
}
