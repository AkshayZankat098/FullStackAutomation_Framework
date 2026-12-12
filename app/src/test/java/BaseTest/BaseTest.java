package BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;

import PageObjectFile.Flipkart;
import PageObjectFile.GmailCalendar;
import PageObjectFile.GoogleForm;
import PageObjectFile.LeetCode;
import PageObjectFile.Practice;
import PageObjectFile.Qkart;
import PageObjectFile.YouTube;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public WebDriver driver;

    // ✅ Create Object of PageObject Classes
    protected Qkart Qkart;
    protected Flipkart flipkart;
    protected GmailCalendar gmailCalendar;
    protected GoogleForm googleForm;
    protected LeetCode leetCode;
    protected YouTube youTube;
    protected Practice practice;

    public BaseTest() {

        String browser = "chrome";
        String URL = "https://calendar.google.com/";
        String browserLower = browser.toLowerCase();
        

        if (browserLower.equals("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        } else if (browserLower.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();

        } else {

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.get(URL);

        //✅ Initialize Page Object
        Qkart = new Qkart(driver);
        flipkart = new Flipkart(driver);
        gmailCalendar = new GmailCalendar(driver);
        googleForm = new GoogleForm(driver);
        leetCode = new LeetCode(driver);
        youTube = new YouTube(driver);  
        practice = new Practice(driver);
        
    }
    
    @AfterSuite(alwaysRun = true)
    public void CloseBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}

/* 

1. WebDriver Initialization – Creates WebDriver object.
2. Cross-Browser Testing – Supports Chrome, Edge and Firefox.
3. WebDriverManager – Automatically manages browser driver binaries.
4. Browser Selection – Selects browser
5. Browser Maximization – Maximizes browser window.
6. Manage Application URL Launch
7. Page Object Initialization – Initializes Page Object classes.
8. Driver Sharing – Passes the same WebDriver instance to all Page Objects.
9. Browser Cleanup – Uses @AfterSuite to close the browser.
10. Null Check – Checks driver before quitting.

 */

