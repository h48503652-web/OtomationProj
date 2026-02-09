package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    private static ExtentReports extent;
    private static ExtentSparkReporter spark;
    protected ExtentTest test;

    @BeforeAll
    public static void initReport() {
        extent = new ExtentReports();
        spark = new ExtentSparkReporter("target/BtlReport.html");
        spark.config().setReportName("ביטוח לאומי - דוח אוטומציה");
        spark.config().setDocumentTitle("תוצאות בדיקה");
        extent.attachReporter(spark);
    }

    @RegisterExtension
    TestWatcher watcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            test.log(Status.FAIL, "הטסט נכשל: " + cause.getMessage());
            String screenshotPath = captureScreenshot(context.getDisplayName());
            test.fail("צילום מסך של הכישלון:",
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }

        @Override
        public void testSuccessful(ExtensionContext context) {
            test.log(Status.PASS, "הטסט עבר בהצלחה!");
        }
    };

    @BeforeEach
    public void setup(TestInfo testInfo) {
        test = extent.createTest(testInfo.getDisplayName());
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.btl.gov.il/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterAll
    public static void tearDownReport() {
        extent.flush();
    }

    public String captureScreenshot(String testName) {

        String cleanTestName = testName.replaceAll("[^a-zA-Z0-9.-]", "_");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destPath = System.getProperty("user.dir") + "/target/screenshots/" + cleanTestName + ".png";
        File destination = new File(destPath);

        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destPath;
    }
}