import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestClass1 {


    public static WebDriver driver;

    @BeforeMethod
    public void launchBrowser() {
         driver = new ChromeDriver();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         driver.manage().window().maximize();
        System.out.println("Launching browser...");
    }
    @Test
    public void test1() {

        driver.navigate().to("https://www.automationtalks.com");
        System.out.println("the title of the page is: " + driver.getTitle());

    }
    @Test
    public void test2() {
        driver.navigate().to("https://www.automationtalks.com");
        System.out.println("the title of the page is: " + driver.getTitle());

    }
    @Test
    public void test3() {
        driver.navigate().to("https://www.automationtalks.com");
        System.out.println("the title of the page is: " + driver.getTitle());

    }
    @AfterMethod
    public void quitBrowser() {
        driver.quit();
        System.out.println("Quitting browser...");
        System.out.println("test completed");

    }
}
