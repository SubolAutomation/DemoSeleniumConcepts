package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;


public class MyListeners  implements ITestListener
{
	ExtentReports  extentReport;
	ExtentTest     extentTest;
	
public void onStart(ITestContext context) 
{
	extentReport = ExtentReportManager.generateExtentReport();
		
}
	
	
    
public void onTestStart(ITestResult result) 
{	
	String testName = result.getName();
    extentTest = extentReport.createTest(testName);
	extentTest.log(Status.INFO, testName+ " Test Cases started Executing");	
		
}
	
	
	
   
public void onTestSuccess(ITestResult result) 
{	
	String testName = result.getName();
	extentTest.log(Status.PASS, testName+ " Test Passed");	
	   
}
	
	
	
 public void onTestFailure(ITestResult result) 
{
	String testName = result.getName();
	extentTest.log(Status.INFO, result.getThrowable());
	extentTest.log(Status.FAIL, testName+ " Test Failed");   
       
}
	
	
	
	
public void onTestSkipped(ITestResult result) 
{
	String testName = result.getName();
	extentTest.log(Status.INFO, result.getThrowable());
	extentTest.log(Status.SKIP, testName+ " Test Skipped");
		
	   
}
	
	

	
public void onFinish(ITestContext context) 
{
	 extentReport.flush();
	 
	   
}
	
	
	

}
