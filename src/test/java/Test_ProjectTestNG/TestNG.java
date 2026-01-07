package Test_ProjectTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class TestNG {

    public String baseUrl = "https://anhtester.com";
    String driverPath = "C:\\Chromedriver\\chromedriver-win64\\chromedriver.exe";
    public WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", driverPath);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void verifyHomepageTitle() throws InterruptedException {
        driver.get(baseUrl);
        Thread.sleep(2000);
        String expectedTitle = "Anh Tester - Automation Testing";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
