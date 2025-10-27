import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class PracticeSoftwareTestingTest {
    private WebDriver driver;
    private WebDriverWait wait5;

    private static final String URL = "https://practicesoftwaretesting.com/";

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

    @Test //Anna S
    public void testCategoriesDropdownMenuLinks() {

        driver.get(URL);
        driver.manage().window().maximize();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-test='nav-categories']")));

        driver.findElement(By.xpath("//a[@data-test='nav-categories']")).click();

        WebElement handTools = driver.findElement(By.xpath("//a[@data-test='nav-hand-tools']"));
        WebElement powerTools = driver.findElement(By.xpath("//a[@data-test='nav-power-tools']"));
        WebElement otherTools = driver.findElement(By.xpath("//a[@data-test='nav-other']"));
        WebElement specialTools = driver.findElement(By.xpath("//a[contains(text(),'Special Tools')]"));
        WebElement retails = driver.findElement(By.xpath("//a[contains(text(),'Rentals')]"));

        Assert.assertEquals(handTools.getAttribute("href"), "https://practicesoftwaretesting.com/category/hand-tools");
        Assert.assertEquals(powerTools.getAttribute("href"), "https://practicesoftwaretesting.com/category/power-tools");
        Assert.assertEquals(otherTools.getAttribute("href"), "https://practicesoftwaretesting.com/category/other");
        Assert.assertEquals(specialTools.getAttribute("href"), "https://practicesoftwaretesting.com/category/special-tools");
        Assert.assertEquals(retails.getAttribute("href"), "https://practicesoftwaretesting.com/rentals");
    }

    @Test //Anna S
    public void testHandToolsCheckbox() {

        driver.get(URL);
        driver.manage().window().maximize();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),' Hand Tools ')]")));

        driver.findElement(By.xpath("//*[contains(text(),' Hand Tools ')]")).click();

        String[] dataTestValues = {
                " Hammer ",
                " Hand Saw ",
                " Wrench ",
                " Screwdriver ",
                " Pliers ",
                " Chisels ",
                " Measures "
        };

        for (String value : dataTestValues) {
            WebElement checkbox = driver.findElement(By.xpath("//label[contains(text(),'" + value + "')]//input"));

            Assert.assertTrue(checkbox.isSelected());
        }
    }

    @Test //Anna S
    public void testHammerAddToCart() {

        driver.get(URL);
        driver.manage().window().maximize();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(text(),' Hammer ')]")));

        driver.findElement(By.xpath("//label[contains(text(),' Hammer ')]")).click();
        driver.findElement(By.xpath("//h5[contains(text(), ' Thor Hammer ')]")).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart")));

        driver.findElement(By.id("btn-add-to-cart")).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-test='nav-cart']")));

        driver.findElement(By.xpath("//a[@data-test='nav-cart']")).click();

        wait5.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//span[@class='product-title']"), "Thor Hammer "));

        Assert.assertEquals(driver.findElement(By.xpath("//span[@class='product-title']")).getText(), "Thor Hammer ");
        Assert.assertEquals(driver.findElement(By.xpath("//input[@data-test='product-quantity']")).getAttribute("min"), "1");
        Assert.assertEquals(driver.findElement(By.xpath("//td[@data-test='cart-total']")).getText(), "$11.14");
    }

    @Test //Anna S
    public void testDeleteHandSawFromCart() {

        driver.get(URL);
        driver.manage().window().maximize();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(text(), ' Hand Saw ')]"))).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//h5[contains(text(), ' Wood Saw ')]"))).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='btn-add-to-cart']"))).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-test='nav-cart']"))).click();

        wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='btn btn-danger']"))).click();

        wait5.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='ng-star-inserted']")));

        Assert.assertEquals(driver.findElement(By.xpath("//p[@class='ng-star-inserted']")).getText(), "The cart is empty. Nothing to display.");
    }

}

