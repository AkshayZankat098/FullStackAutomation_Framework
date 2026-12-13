package TestFiles.Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

    public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();

    try {
    driver.manage().window().maximize();

    driver.get("https://crio-qkart-frontend-qa.vercel.app/");
    List<WebElement> LS = driver.findElements(By.xpath("//div[@class='MuiCardContent-root css-1qw96cp']//p[@class='MuiTypography-root MuiTypography-body1 css-yg30e6']"));


    for (WebElement Product_Element : LS) {
        System.out.println(Product_Element.getText());
    }
    
    }
    
    finally {
    driver.quit();
    }

}
}
