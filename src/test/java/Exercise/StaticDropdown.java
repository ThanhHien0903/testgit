package Exercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;
import java.util.Objects;

public class StaticDropdown {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.drive", "C:\\Chromedriver\\chromedriver-win64\\chromedrive.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");


        // CHECKBOX
        System.out.println("Checkbox isSelected: " + driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
        driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
        System.out.println("Checkbox isSelected: " + driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
        //Count the number of checkboxes
        System.out.println("Count the number of Checkbox: " + driver.findElements(By.cssSelector("input[type='checkbox']")).size());

        // UI Element disable/enable


        System.out.println("Is enable: "+ driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).isEnabled());
        // => Khi in ra thì trả về True trong khi trên giao diện, nếu chưa click "Round Trip", UI "Return date" nhìn thì như bị vô hiệu hóa(màu mờ), nhưng vẫn có thể click vào chọn đc ngày :))))
        // => Làm sao bạn biết được rằng nó ít nhất đã bị vô hiệu hóa với giao diện người dùng
        // => Cần hiểu thuộc tính nào sẽ thay đổi trong HTML khi một cái gì đó bị vô hiệu hóa và cta sẽ lấy thuộc tính đó bằng phương thức "Get Attribute" và xem tên thuộc tính đó, trạng thái của nó trước và sau khi vô hiệu hóa

        System.out.println("check display and opacity before click Round Trip: " + driver.findElement(By.xpath("//div[@id='Div1']")).getDomAttribute("style"));
        driver.findElement(By.xpath("//input[@id='ctl00_mainContent_rbtnl_Trip_1']")).click();
        System.out.println("check display and opacity After click Round Trip: " + driver.findElement(By.xpath("//div[@id='Div1']")).getDomAttribute("style"));
        if (Objects.requireNonNull(driver.findElement(By.xpath("//div[@id='Div1']")).getDomAttribute("style")).contains("0.5")){
            System.out.println("Its enable: ");
            Assert.assertTrue(true);
        }
        else {
            Assert.assertTrue(false);
        }
        driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).click();
        System.out.println("Is enable: "+ driver.findElement(By.xpath("//input[@name='ctl00$mainContent$view_date2']")).isEnabled());
        //HANDLING CALENDAR
        driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();


        //dropdown with select tag -static
        WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

        //tạo đối tượng của lớp này
        Select dropdown = new Select(staticDropdown);
        // So how would you know whether dropdown is static or not?
        // => if the tag name is select,then definitely that will be static.So options will not change.
        dropdown.selectByIndex(3);
        // want to know whether USD is selected or not, and how do you know what is the text of that WebElement?
        System.out.println(dropdown.getFirstSelectedOption().getText());

        //you want to select option based upon the visible text.
        dropdown.selectByVisibleText("AED");
        System.out.println(dropdown.getFirstSelectedOption().getText());


        // Auto dropdown => dropdown dựa trên input đầu vào
        // ví dụ khi search chữ "ai" thì sẽ có dropdown thả xuống gợi ý liên quan đến chữ "ai"
        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);
        List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
        for(WebElement option : options){
            System.out.println("Option: " + option.getText());
            if(option.getText().equalsIgnoreCase("India")){
                option.click();
                break;
            }
        }
        Thread.sleep(4000);
        driver.close();
    }
 }
