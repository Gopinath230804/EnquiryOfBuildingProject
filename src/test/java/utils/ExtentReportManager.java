package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.*;

import java.io.File;

public class ExtentReportManager implements ITestListener {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {

        ExtentSparkReporter sparkReporter =
                new ExtentSparkReporter(
                        System.getProperty("user.dir")
                                + "/ExtentReports/IshaHomesReport.html");

        sparkReporter.config().setDocumentTitle("Isha Homes Automation Report");
        sparkReporter.config().setReportName("Functional Test Results");
        sparkReporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project", "Isha Homes");
        extent.setSystemInfo("Framework", "Selenium TestNG POM");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest =
                extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed ✅");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, result.getThrowable());

        try {
            // Get driver from BaseTest
            WebDriver driver =
                    ((BaseTest) result.getInstance()).driver;

            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = System.getProperty("user.dir")
                    + "/ExtentReports/"
                    + result.getMethod().getMethodName() + ".png";

            File dest = new File(path);
            src.renameTo(dest);

            test.get().addScreenCaptureFromPath(path);

        } catch (Exception e) {
            test.get().warning("Screenshot capture failed");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().log(Status.SKIP, "Test Skipped ⚠️");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}