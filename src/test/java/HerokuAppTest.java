import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class HerokuAppTest {

    private WebDriver driver;
    private WebDriverWait wait5;

    static private class JSUtils {
        /**
         * Removes all iframes, popups, overlays, and ads from the current page.
         * Useful for clearing obstructive UI elements before interacting with elements.
         */
        public static void removeIframesAndAds(WebDriver driver) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("document.querySelectorAll('iframe, .popup, .overlay, .ads').forEach(e => e.remove());");
        }

        public static void scrollToBottom(WebDriver driver) {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        }
    }

    @BeforeMethod //Alexey V
    public void startBeforeTest() {
        driver = new ChromeDriver();
        wait5 = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @AfterMethod //Alevtina
    public void tearDown(ITestResult result) {
        // Закрываем браузер, только если тест прошёл успешно
        if (result.getStatus() == ITestResult.SUCCESS && driver != null) {
            driver.quit();
        }
    }

    @Test //Alex M
    public void testAddElement() {

        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[contains(text(), 'Add/Remove Elements')]")).click();
        driver.findElement(By.xpath("//button[@onclick='addElement()']")).click();

        String result = driver.findElement(By.xpath("//div[@id=\"elements\"]")).getText();

        Assert.assertTrue(result.contains("Delete"), "Text is not found");
    }

    @Test //Alex M
    public void testContextMenu() {

        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);

        driver.findElement(By.xpath("//a[contains(@href, 'context')]")).click();

        WebElement boxToCallContextMenu = driver.findElement(By.id("hot-spot"));
        actions.contextClick(boxToCallContextMenu).perform();

        Alert alert = driver.switchTo().alert();

        Assert.assertEquals(alert.getText(), "You selected a context menu",
                "Context menu did not show up");
    }

    @Test //Alex M
    public void testDropDown() {

        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[contains(@href, 'dropdown')]")).click();
        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        List<String> expectedValues = List.of("Please select an option", "Option 1", "Option 2");
        List<String> actualValues = dropdown.getOptions()
                .stream().map(WebElement::getText).map(String::trim).toList();

        Assert.assertEquals(actualValues, expectedValues);
    }
}

