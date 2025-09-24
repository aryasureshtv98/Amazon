
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.amazon.in/");
        String currentURL = driver.getCurrentUrl();
        if(currentURL.contains("amazon"))
        {
            System.out.println("Test Case passed, URL contains amazon");
        }
        else
        {
            System.out.println("Test Case failed, URL doesnot contains amazon");
        }
        System.out.println("end Test case: testCase01");
    }
    
    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.amazon.in/");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            WebElement searchBox = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("twotabsearchtextbox"))
            );
            searchBox.sendKeys("laptop");
            searchBox.sendKeys(Keys.ENTER);
            List<WebElement> prodtitles=driver.findElements(By.xpath("//div[@data-cy='title-recipe']"));
            boolean flag=false;
            for (WebElement prodtitle:prodtitles)
            {
                String text=prodtitle.getText();
                if(text.contains("Laptop"))
                {
                    flag=true;
                    break;
                }
            }
            if(flag)
            {
                System.out.println("Test Case passed, Search term found in the product titles or descriptions!");
            }
            else
            {
                System.out.println("Test Case failed, Search term NOT found in the product titles or descriptions.");
            }
            
            System.out.println("end Test case: testCase02");

    }
    
    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement elect = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.xpath("//body[1]/div[1]/header[1]/div[1]/div[4]/div[2]/div[2]/div[1]/a[8]"))
        );
        elect.click();
        Thread.sleep(2000);
        String currentURL=driver.getCurrentUrl();
        if (currentURL.contains("electronics"))
        {
            System.out.println("Test Case passed, URL contains electronics"); 
        }
        else
        {
            System.out.println("Test Case failed, URL doesnot contains electronics");
        }
        System.out.println("end Test case: testCase03");
    }
}
