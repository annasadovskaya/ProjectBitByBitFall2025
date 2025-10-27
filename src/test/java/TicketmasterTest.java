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
import java.time.Duration;

public class TicketmasterTest {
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

    @Test //Aleksandra R
    public void testGetConcerts() throws InterruptedException {
        driver.get("https://www.ticketmaster.com/discover/washington-dc");

        WebElement concertsButton = driver.findElement(By.xpath("//a[@data-testid='Concerts']"));
        concertsButton.click();
        Thread.sleep(1200);

        WebElement seeAllConcertsButton = driver.findElement(By.xpath("//*[@id=\":r1:-Concerts\"]/div[1]/div/a"));
        seeAllConcertsButton.click();

        WebElement concertTickets = driver.findElement(By.xpath("//*[@id=\"main-content\"]/div[1]/div/h1"));
        Assert.assertEquals(concertTickets.getText(), "CONCERT TICKETS");
    }

    @Test //Aleksandra R
    public void filterWork() throws InterruptedException {
        driver.manage().window().maximize();

        driver.get("https://www.ticketmaster.com/discover/washington-dc");

        WebElement concertsButton = driver.findElement(By.xpath("//a[@data-testid='Concerts']"));
        concertsButton.click();
        Thread.sleep(1200);

        WebElement cookies = driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]"));
        cookies.click();
        Thread.sleep(1000);

        WebElement seeAllConcertsButton = driver.findElement(By.xpath("//*[@id=\":r1:-Concerts\"]/div[1]/div/a"));
        seeAllConcertsButton.click();

        WebElement dropdownButton = driver.findElement(By.xpath("//button[@data-testid='category-filter']"));
        dropdownButton.click();
        Thread.sleep(2000);

        WebElement bluesGenreButton = driver.findElement(By.xpath("//*[@id=\":Radam:\"]/li[4]/a"));

        Actions actions = new Actions(driver);
        actions.scrollToElement(bluesGenreButton).perform();

        bluesGenreButton.click();
        Thread.sleep(2000);

        WebElement bluesGenre = driver.findElement(By.xpath("//*[@id=\"main-content\"]/div[1]/div/h1"));
        Assert.assertEquals(bluesGenre.getText(), "BLUES");
    }


}

