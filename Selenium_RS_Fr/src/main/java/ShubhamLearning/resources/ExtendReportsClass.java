package ShubhamLearning.resources;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportsClass {
public static 	ExtentSparkReporter sparkReporter;

public static  ExtentReports extent;
	public static ExtentReports getExtendReportObjects() {
		String path =  ".\\reports1\\ExtentReport.html";
		sparkReporter = new ExtentSparkReporter(path);
		sparkReporter.config().setReportName("Web Automation Results");
		sparkReporter.config().setDocumentTitle("Test Results");
		sparkReporter.config().setTheme(Theme.DARK);

		ExtentReports extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Computer Name", "localhost");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("Tester Name", "Shubham");
		extent.setSystemInfo("os", "Windows10");
		extent.setSystemInfo("Browser name", "Chrome");

		return extent;
	}
	
	public static ExtentReports getExtendReportObjects2() {
	String repName;
	String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());// time stamp
	repName = "Test-Report-" + timeStamp + ".html";

	sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);// specify location of the report

	sparkReporter.config().setDocumentTitle("Automation Report"); // TiTle of report
	sparkReporter.config().setReportName("Functional Testing"); // name of the report
	sparkReporter.config().setTheme(Theme.DARK);
	extent = new ExtentReports();
	extent.attachReporter(sparkReporter);

	extent.setSystemInfo("Computer Name", "localhost");
	extent.setSystemInfo("Environment", "QA");
	extent.setSystemInfo("Tester Name", "Shubham");
	extent.setSystemInfo("os", "Windows10");
	extent.setSystemInfo("Browser name", "Chrome");
	return extent;
	}
}
