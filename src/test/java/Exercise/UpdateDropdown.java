package Exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class UpdateDropdown {
    public static void main(String[] args) throws InterruptedException{
        System.setProperty("webdriver.chrome.drive", "C:\\Chromedriver\\chromedriver-win64\\chromedrive.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.spicejet.com/");

        // CHECKBOX
        System.out.println(driver.findElement(By.xpath("(//*[name()='circle'])[6]")).isSelected());
        driver.findElement(By.xpath("(//*[name()='circle'])[6]")).click();
        System.out.println(driver.findElement(By.xpath("(//*[name()='circle'])[6]")).isSelected());
        Thread.sleep(3000);
        //Count the number of checkbox
        System.out.println("Number of checkbox: " + driver.findElements(By.xpath("//div[@class='css-1dbjc4n r-7o8qx1']")).size());


        // UI element disable/enable
        System.out.println(driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-5njf8e r-1otgn73']")).isEnabled());
        driver.findElement(By.xpath("(//*[name()='circle'])[3]")).click();
        //check disable/enable
        System.out.println(driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-11u4nky r-z2wwpe r-1phboty r-rs99b7 r-1loqt21 r-13awgt0 r-ymttw5 r-5njf8e r-1otgn73']")).isEnabled());

        // Dynamic dropdown
        driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']")).click();
        driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-b5h31w r-95jzfe']//div[text()='Agartala Airport']")).click();
        driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-b5h31w r-95jzfe']//div[text()='Sardar Vallabhbhai Patel International Airport']")).click();

        // Handling Calendar UI





        // Static dropdown => Vòng lặp khi muốn chọn nhiều lần
        // driver.findElement(By.xpath("//div[@data-testid='home-page-travellers']")).click();
//        int i=1;
//        while(i<5) {
//            driver.findElement(By.id("hrefIncAdt")).click();
//            i++;
//        }


//        for(int i=1;i<5;i++) {
//            driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
//        }
//        driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']")).click();
//
//        Assert.assertEquals(driver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']")).getText(), "5 Adult");

        driver.close();
    }
}
