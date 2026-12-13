package TestFiles.Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import groovyjarjarantlr4.v4.parse.ANTLRParser.wildcard_return;

public class Practice {

    public static void main(String[] args) {

    WebDriver driver = new ChromeDriver();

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
}
