package TestFiles.Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;



public class Practice {

    WebDriver driver = new ChromeDriver();
    public static void main(String[] args) {

    Practice PC = new Practice();

    PC.dropdown();

    }
    

    public void test () {

    try {

    driver.manage().window().maximize();

    /* ist<WebElement> LS = driver.findElements(By.xpath("//div[@class='MuiCardContent-root css-1qw96cp']//p[@class='MuiTypography-root MuiTypography-body1 css-yg30e6']"));
    for (WebElement Product_Element : LS) {
        System.out.println(Product_Element.getText());
    } */

    // Handle two tabes in one chrome and handle multiple browsers

    String tab1 = driver.getWindowHandle();
    driver.switchTo().newWindow(WindowType.TAB);
    String tab2 = driver.getWindowHandle();
    driver.switchTo().window(tab1);
    driver.get("https://www.google.com");
    driver.switchTo().window(tab2);
    driver.get("https://www.amazon.com");


    WebDriver driver2 = new ChromeDriver();
    String tab3 = driver2.getWindowHandle();
    driver2.switchTo().newWindow(WindowType.TAB);
    String tab4 = driver2.getWindowHandle();
    driver2.switchTo().window(tab3);
    driver2.get("https://www.google.com");
    driver2.switchTo().window(tab4);
    driver2.get("https://www.amazon.com");

   driver.findElement(By.xpath(tab4)).click();  
    
    }
    
    finally {
        driver.quit();
    }
    }

    public void dropdown (){

        driver.get("http://192.168.27.132/COSEC/Login/Login");
         
        WebElement drop = driver.findElement(By.xpath("//select[@id='cboLang']"));
        Select SL = new Select(drop);
        SL.selectByVisibleText("English");

       WebDriverWait WL = new WebDriverWait(driver, Duration.ofSeconds(30));

       
    }


            
}

