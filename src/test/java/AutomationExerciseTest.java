import org.openqa.selenium.Alert;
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
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
import java.io.File;
import java.time.Duration;

public class AutomationExerciseTest {
    private WebDriver driver;
    private WebDriverWait wait5;

    private static final String AUTOEX_URL = "https://automationexercise.com";
    private static final String USERNAME = "User_1";
    private static final String EMAIL = "user@gmail.com";
    private static final String SUBJECT = "subject";
    private static final String MESSAGE = "Hello World";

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

    @Test //Alexey V
    public void testContactUsSubmit() {
        driver.get(AUTOEX_URL);
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[text()=' Contact us']")).click();

        driver.findElement(By.name("name")).sendKeys(USERNAME);
        driver.findElement(By.name("email")).sendKeys(EMAIL);
        driver.findElement(By.name("subject")).sendKeys(SUBJECT);
        driver.findElement(By.name("message")).sendKeys(MESSAGE);

        JSUtils.removeIframesAndAds(driver);

        driver.findElement(By.name("submit")).click();
        driver.switchTo().alert().accept();

        WebElement alertSuccess = driver.findElement(By.xpath("//div[contains(@class, 'alert-success')]"));
        Assert.assertEquals(alertSuccess.getText(), "Success! Your details have been submitted successfully.");
    }

    @Test //Alexey V
    public void testAddToCart() {
        driver.get(AUTOEX_URL);
        driver.manage().window().maximize();

        JSUtils.removeIframesAndAds(driver);

        // Find Better XPath
        WebElement addToCart = driver.findElement(By.xpath("//img[@src='https://automationexercise.com/get_product_picture/1']/following-sibling::a"));

        Actions actions = new Actions(driver);

        actions
                .scrollByAmount(0, 500)
                .perform();

        actions.moveToElement(addToCart).perform();

        wait5.until(ExpectedConditions.elementToBeClickable(addToCart));

        addToCart.click();

        wait5.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//u[text() = 'View Cart']")))).click();

        Assert.assertEquals(driver.findElement(By.xpath("//a[text() = 'Blue Top']")).getText(),"Blue Top");
    }

    @Test //Alexey V
    public void testScrollUpButton() throws InterruptedException {
        driver.get(AUTOEX_URL);
        driver.manage().window().maximize();

        JSUtils.scrollToBottom(driver);
        JSUtils.removeIframesAndAds(driver);

        driver.findElement(By.id("scrollUp")).click();

        // getWait здесь почему то не работает
        Thread.sleep(2000);

        // проверяем, что страница вверху
        long scrollY = (long) ((JavascriptExecutor) driver)
                .executeScript("return window.pageYOffset;");
        Assert.assertTrue(scrollY <= 5, "Страница не прокрутилась вверх. scrollY=" + scrollY);
    }

    @Test //Alexey V
    public void testLoginFielld() {
        driver.get(AUTOEX_URL);

        WebElement loginButton = driver.findElement(By.xpath("//*[@id='header']/div/div/div/div[2]/div/ul/li[4]/a/i"));

        loginButton.click();

        WebElement loginField = driver.findElement(By.cssSelector("[data-qa='login-email']"));
        loginField.sendKeys("hellomail.com");

        String validationMessage = loginField.getAttribute("validationMessage");

        WebElement loginButton2 = driver.findElement(By.cssSelector("[data-qa='login-button']"));
        loginButton2.click();

        Assert.assertTrue(validationMessage.contains("Please include an '@'"),
                "Expected validation message not displayed!");
    }

    @Test //Alexey V
    public void testVisible() {

        driver.get(AUTOEX_URL);

        Assert.assertTrue(driver.getTitle().equals("Automation Exercise"));

        WebElement testCasesButton = driver.findElement(By.xpath("//a[contains(text(),'Test Cases')]"));

        testCasesButton.click();

        Assert.assertTrue(driver.getTitle().equals("Automation Practice Website for UI Testing - Test Cases"));
    }

    @Test //Anna S
    public void testSearchProduct() {

        driver.get(AUTOEX_URL);
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[text()=' Products']")).click();

        wait5.until(ExpectedConditions.titleIs("Automation Exercise - All Products"));

        driver.findElement(By.xpath("//input[@id='search_product']")).sendKeys("Blue Top");
        driver.findElement(By.xpath("//button[@id='submit_search']")).click();

        WebElement textResult = wait5.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Searched Products')]")));

        Assert.assertEquals(textResult.getText().toLowerCase(), "searched products");

        Assert.assertEquals(driver.findElement(By.xpath("//div[@class='productinfo text-center']/p")).getText(), "Blue Top");
    }

    @Test //Dinara G
    public void testCasesPageTest() {
        //1. Launch browser
        //2. Navigate to url 'http://automationexercise.com'
        driver.get("https://automationexercise.com");
        String homePageTitle = driver.getTitle();
        //3. Verify that home page is visible successfully
        Assert.assertEquals(homePageTitle, "Automation Exercise");
        //4. Click on 'Test Cases' button
        WebElement testCasesButton = driver.findElement(By.xpath("//a[contains(text(),'Test Cases')]"));
        testCasesButton.click();
        //5. Verify user is navigated to test cases page successfully
        Assert.assertEquals(driver.getTitle(), "Automation Practice Website for UI Testing - Test Cases");
    }

    @Ignore
    //The test fails due to an issue with uploading file. We're in a new repo now, the path is different. Tbh, I don't even know if you are able to create this file in my repo))
    @Test //Dinata G
    public void connectUsPageTest() {
        //1. Launch browser
        //2. Navigate to url 'http://automationexercise.com'
        driver.get("https://automationexercise.com");
        //3. Verify that home page is visible successfully
        Assert.assertEquals( driver.getTitle(), "Automation Exercise");

        // 4. Click on 'Contact Us' button
        WebElement contactUsButton = driver.findElement(By.xpath("//a[contains(text(),'Contact us')]"));
        contactUsButton.click();
        //5. Verify 'GET IN TOUCH' is visible
        WebElement getInTouchText = driver.findElement(By.xpath("//h2[@class='title text-center' and text()='Get In Touch']"));
        Assert.assertEquals(getInTouchText.getText(), "GET IN TOUCH");
        Assert.assertTrue(getInTouchText.isDisplayed());

        //6. Enter name, email, subject and message
        driver.findElement(By.xpath("//input[@data-qa='name']")).sendKeys("Name Test");
        driver.findElement(By.xpath("//input[@data-qa='email']"))
                .sendKeys("testemail@gmail.com");
        driver.findElement(By.xpath("//input[@data-qa='subject']")).sendKeys("Return");
        driver.findElement(By.xpath("//textarea[@data-qa='message']"))
                .sendKeys("Some Super Awesome Message!!");

        //7. Upload file
        WebElement uploadButton = driver.findElement(By.xpath("//input[@name='upload_file']"));
        File uploadFile = new File("/Volumes/data/RedRover_2025/Project1/src/main/resources/report.csv");
        String absolutePath = uploadFile.getAbsolutePath();
        uploadButton.sendKeys(absolutePath);

        //8. Click 'Submit' button
        driver.findElement(By.xpath("//input[@data-qa='submit-button']")).click();
        //9. Click OK button
        Alert alert = driver.switchTo().alert();
        alert.accept();

        //10. Verify success message 'Success! Your details have been submitted successfully.' is visible
        WebElement alertSuccess = driver.findElement(By.xpath("//div[contains(@class, 'alert-success')]"));
        Assert.assertEquals(alertSuccess.getText(),"Success! Your details have been submitted successfully.");

        //11. Click 'Home' button and verify that landed to home page successfully
        driver.findElement(By.xpath("//a[@class='btn btn-success']")).click();
        Assert.assertEquals( driver.getTitle(), "Automation Exercise");
    }

}
