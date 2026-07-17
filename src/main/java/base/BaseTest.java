package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.ScreenshotUtility;
import java.io.IOException;
import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest testLog;

    @BeforeSuite
    public void setupReportingEngine() {
        // Initializes the reporting setup inside target folder
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/AutomationExtentReport.html");
        spark.config().setReportName("MakeMyTrip Automation Execution Summary");
        spark.config().setDocumentTitle("Test Execution Reports");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Environment", "QA Production");
        extent.setSystemInfo("Automation Specialist", "Student Assignment");
    }

    @BeforeMethod
    public void setUp(Method method) {
        // Automatically creates a test case node matching your test method name
        testLog = extent.createTest(method.getName());
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        testLog.log(Status.INFO, "Chrome browser instance successfully initialized.");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            testLog.log(Status.FAIL, "Test Script Execution Failed: " + result.getThrowable());
            
            try {
                // 1. Keeps your local file-saving utility script running
                ScreenshotUtility.capture(driver, "Failure_" + result.getName());
                System.out.println("[INFO] Test failure captured in Screenshots/ folder.");
                
                // 2. Embeds screenshot as a Base64 string directly inside the HTML report page
                String base64Image = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                testLog.addScreenCaptureFromBase64String(base64Image, "Runtime Exception Visual Log");
            } catch (IOException e) {
                System.err.println("[ERROR] Failed handling test breakdown screenshot steps: " + e.getMessage());
            }
        } else if (ITestResult.SUCCESS == result.getStatus()) {
            testLog.log(Status.PASS, "Test Executed Successfully without active warnings.");
        } else if (ITestResult.SKIP == result.getStatus()) {
            testLog.log(Status.SKIP, "Test Method Execution Bypassed/Skipped.");
        }

        if (driver != null) {
            driver.quit();
            testLog.log(Status.INFO, "Browser session closed down.");
        }
    }

    @AfterSuite
    public void compileReports() {
        // Flushes configuration blocks out to write the concrete report file 
        if (extent != null) {
            extent.flush();
        }
    }
}
