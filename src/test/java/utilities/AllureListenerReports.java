package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import io.qameta.allure.Attachment;
import testBase.BaseClass2;

public class AllureListenerReports implements ITestListener {

    private static String getTestMethodName(ITestResult result) {
        return result.getMethod().getMethodName();
    }

    // Attach Screenshot to Allure
    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] saveFailureScreenShot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    // Attach Text Log to Allure
    @Attachment(value = "{0}", type = "text/plain")
    public static String saveTextLog(String message) {
        return message;
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Execution Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Execution Finished: " + context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + getTestMethodName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + getTestMethodName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test Failed: " + getTestMethodName(result));

        WebDriver driver = BaseClass2.getDriver();   // ✅ ThreadLocal getter

        if (driver != null) {
            saveFailureScreenShot(driver);
            saveTextLog(getTestMethodName(result) + " failed and screenshot attached.");
        } else {
            System.out.println("Driver is NULL. Screenshot not captured.");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + getTestMethodName(result));
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("Test failed within success percentage: " + getTestMethodName(result));
    }
}
