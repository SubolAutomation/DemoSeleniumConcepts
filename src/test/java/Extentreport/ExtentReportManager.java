package Extentreport;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	
 public ExtentSparkReporter sparkReporter;    //UI of the report
 public ExtentReports extent;                // populate common info on the report
 public ExtentTest test;      // creating test cases entries in the report and update of the test method.
	
	
public void onStart(ITestContext context)
{
	
	sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myReport.html");
	
	sparkReporter.config().setDocumentTitle("Automation Report");   // Title of Report
	sparkReporter.config().setReportName("Functional Testing");    // name of the report
	sparkReporter.config().setTheme(Theme.DARK);
	
     extent = new ExtentReports();
     extent.attachReporter(sparkReporter);
     
	 extent.setSystemInfo("Operating System", "windows10");
	 extent.setSystemInfo("Tester Name", "Subol Kumar");
	 extent.setSystemInfo("Browser Name", "Chrome");
	 extent.setSystemInfo("Environment", "QA");
}
	
	

public void onTestSuccess(ITestResult result)
{
	 test= extent.createTest(result.getName());    //create a new entry in the report
	 test.log(Status.PASS, "Test case PASSED is:"  +result.getName());  // update status p/f/s
	 
}


public void onTestFailure(ITestResult result)
{
	test= extent.createTest(result.getName());
	test.log(Status.FAIL, "Test case FAILED is:"  +result.getName());
    test.log(Status.FAIL, "Test case FAILES cause is:"  +result.getThrowable());
	
}


public void onTestSkipped(ITestResult result)
{
	test= extent.createTest(result.getName());
	test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());
	
}


public void onFinish(ITestResult result)
{
	extent.flush();
	
}










}
