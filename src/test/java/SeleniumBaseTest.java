import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.time.Duration;

public class SeleniumBaseTest {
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

    @Test //Dinara G
    public void placeholderTextFieldTest() {
        //arrange
        driver.get( "https://seleniumbase.io/demo_page" );
        WebElement placeholderField = driver.findElement(By.id("placeholderText"));
        //act
        var text = placeholderField.getAttribute("placeholder");
        //assert
        Assert.assertEquals(text, "Placeholder Text Field");
    }

    @Test //Dinara G
    public void radioButtonSelectedTest(){
        //arrange
        driver.get( "https://seleniumbase.io/demo_page");
        WebElement radioButton = driver.findElement(By.id("radioButton2"));
        //assert 1
        Assert.assertFalse(radioButton.isSelected());
        //act
        radioButton.click();
        //assert 2
        Assert.assertTrue(radioButton.isEnabled());
    }
    @Test //Dinara G
    public void progressBarStatusTest(){
        //arrange
        driver.get( "https://seleniumbase.io/demo_page");
        //act
        WebElement progressBarStatus = driver.findElement(By.id("progressBar"));
        WebElement progressBarLabel = driver.findElement(By.id("progressLabel"));
        //assert
        Assert.assertEquals(progressBarLabel.getText(), "Progress Bar: (50%)");
        Assert.assertEquals(progressBarStatus.getAttribute("value"), "50");
    }

    @Test //Dinara G
    public void dropdownMenuOnHoverTest(){
        //arrange
        driver.get( "https://seleniumbase.io/demo_page");
        WebElement hoverDropdown = driver.findElement(By.id("myDropdown"));
        //act
        Actions actions = new Actions(driver);
        actions.moveToElement(hoverDropdown).perform();
        WebElement dropdownMenu = driver.findElement(By.className("dropdown-content"));
        //assert
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(dropdownMenu.getText().contains("Link One"));
        softAssert.assertTrue(dropdownMenu.getText().contains("Link Two"));
        softAssert.assertTrue(dropdownMenu.getText().contains("Link Three"));
        softAssert.assertAll();
    }
}
