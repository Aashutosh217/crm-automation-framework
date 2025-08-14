package listenersUtility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import advanceReports.Facebook1;

public class Listeners_Imp implements ITestListener,ISuiteListener {

	ExtentReports report;
	ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		System.out.println("DB connectivity + Rep config");

		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH_mm_ss__dd_MM_yyyy");
		String time = now.format(dtf);

		ExtentSparkReporter spark = new ExtentSparkReporter("D:\\JAVA CODE\\Vtiger-CRM-E3-FW\\AdvanceReport\\"+time+".html");

		spark.config().setDocumentTitle("Vtiger-CRM-E3");
		spark.config().setReportName("Proficient");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();

		report.attachReporter(spark);

		report.setSystemInfo("Browser", "EDGE");
		report.setSystemInfo("window", "11");
		report.setSystemInfo("IDE", "Eclipse");
		report.setSystemInfo("Microsoft office", "16");

	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " started executing.....");
		test = report.createTest(methodName);

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " got passed");
		test.log(Status.PASS, "This is passing");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " got failed and need to take ss");

		test.log(Status.FAIL, "This is failing");

		TakesScreenshot tks = (TakesScreenshot) Facebook1.sdriver;
		String ss = tks.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(ss, methodName);

	}
	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + " got skipped");

		test.log(Status.SKIP, "This is skipping");

	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("DB close + report backup");
		report.flush();
	}

}
