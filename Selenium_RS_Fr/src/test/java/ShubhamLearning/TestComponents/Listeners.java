package ShubhamLearning.TestComponents;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import ShubhamLearning.resources.ExtendReportsClass;

public class Listeners extends BaseTests implements ITestListener {

	ExtentTest test;
	public static ExtentReports extent = ExtendReportsClass.getExtendReportObjects2();
	ThreadLocal<ExtentTest> extentThread = new ThreadLocal<ExtentTest>(); //thread safe 
	public void onStart(ITestContext context) {

		test = extent.createTest(context.getName());
		extentThread.set(test); //unique thread id for all tests 
		
	}

	public void onTestSuccess(ITestResult result) {
		extentThread.get().log(Status.PASS, "Test passed");
	}

	public void onTestFailure(ITestResult result) {
		// test.log(Status.FAIL, "Test Failed");
		extentThread.get().fail(result.getThrowable()); // it will add the reason for failure also
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();

		}
 
		String ScreenshotPath = null;
		try {
			ScreenshotPath = getScreenShot(result.getMethod().getMethodName(), driver);
		} catch (Exception e) {
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(ScreenshotPath, result.getMethod().getMethodName());

	}

	public void onTestSkipped(ITestResult result) {
	}

	public void onFinish(ITestContext testContext) {
		extent.flush();
	}

}
