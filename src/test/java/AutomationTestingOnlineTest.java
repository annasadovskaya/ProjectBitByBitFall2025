
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AutomationTestingOnlineTest {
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

    @Test //Alevtina S
    public void testPriceOfBooking() {
        final int numDays = 5;
        final int expectedTotal = 100 * numDays + 25 + 15;

        driver.get("https://automationintesting.online/");

        wait5.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//label[@for='checkout']/following::input[1]"))).click();

        selectDate(numDays);

        driver.findElement(By.xpath("//button[text()='Check Availability']")).click();

        WebElement bookButton = wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[text()='Book now'])[1]")));

        Actions actions = new Actions(driver);
        actions.moveToElement(bookButton).click().perform();

        String totalText = wait5.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//span[text()='Total']/following-sibling::span"))).getText();

        Assert.assertEquals(expectedTotal, Integer.parseInt(totalText.substring(1)));
    }

    //Alevtina S
    private void selectDate(int daysToAdd) {
        LocalDate today = LocalDate.now();
        LocalDate targetDay = today.plusDays(daysToAdd);

        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");

        int attempt = 1;
        while (attempt <= 12) {
            String currentMonth = driver.findElement(By.className("react-datepicker__current-month")).getText();

            if (targetDay.format(monthFormatter).equalsIgnoreCase(currentMonth)) {
                String targetDayString = String.format("%02d", targetDay.getDayOfMonth());
                driver.findElement(By.xpath("//div[contains(@class, 'react-datepicker__day--0" + targetDayString + "')]")).click();
                break;
            } else {
                driver.findElement(By.className("react-datepicker__navigation--next")).click();
            }
            attempt++;
        }
    }

}

