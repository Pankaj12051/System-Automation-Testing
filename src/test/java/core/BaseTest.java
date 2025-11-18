package core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;

    @BeforeSuite
    public void beforeSuite() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/extent-report.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);

    }

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions opts = new ChromeOptions();
        // read headless from system property if needed
        String headless = System.getProperty("chrome.headless", "false");
        if (headless.equalsIgnoreCase("true")) opts.addArguments("--headless=new");
        opts.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(opts);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
        driver.manage().window().maximize();
        driver.get(utils.ConfigReader.get("base.url"));
    }

    @AfterMethod
    public void teardown() {
        try {
            if (driver != null) driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterSuite
    public void afterSuite() {
        if (extent != null) extent.flush();
    }
}