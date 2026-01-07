package Exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebElement_Practice {
    public static WebDriver WEBDRIVER;
    public static final String RAILWAY_URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    public static void main(String[] args) throws Exception {
        // Khởi tạo driver
        WEBDRIVER = new ChromeDriver();
        WEBDRIVER.manage().window().maximize();
        WEBDRIVER.get(RAILWAY_URL);

        // Đợi phần tử xuất hiện (tối đa 10 giây)
        WebDriverWait wait = new WebDriverWait(WEBDRIVER, Duration.ofSeconds(10));
        WebElement inputUser = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
        inputUser.sendKeys("Admin");

        WebElement inputPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
        inputPassword.sendKeys("admin123");

        Thread.sleep(2000);
        WebElement btnLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
        btnLogin.click();



        Thread.sleep(3000);

        // Đóng trình duyệt
        WEBDRIVER.quit();
    }
}
