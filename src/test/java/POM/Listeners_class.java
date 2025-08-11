package POM;
import org.testng.ITestListener;
import org.testng.ITestContext;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.testng.ITestListener;
//@Listeners(POM.Listeners_class.class)
public class Listeners_class   implements ITestListener
{ 

	public ExtentSparkReporter sparkReporter;
	
	public ExtentReports extent;
	
	public ExtentTest test;
	
	
	public void onStart(ITestContext context)
	{
		String path="C:\\Users\\live tech\\eclipse-workspace\\Maven_Testng\\Listeners_Reports\\myreport.html";
		//sparkReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/myreport.html");
		sparkReporter =new ExtentSparkReporter(path);
		sparkReporter.config().setDocumentTitle("Automation Reports");
		sparkReporter.config().setReportName("Functional Testing");
		
		sparkReporter.config().setTheme(Theme.STANDARD);
		
		extent =new ExtentReports();
		
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("computer name", "local host");
		
		extent.setSystemInfo("Enivornment", "QA");
		
		extent.setSystemInfo("Tester Name", "Pavan");
		
		extent.setSystemInfo("Browser Name", "Chrome");
		

	}
	
	public void onTestSuccess(ITestResult result)
	{
		test= extent.createTest(result.getName());
		test.log(Status.PASS, "Test Case is Passed : "+ result.getName());
		
	}
	
	public void onTestFailure(ITestResult result)
	{
		test= extent.createTest(result.getName());
		test.log(Status.FAIL, "Test Case is FailED : "+ result.getName());
		
		test.log(Status.FAIL, "Test Case  FailED Becaus OF : "+ result.getThrowable());
		
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test= extent.createTest(result.getName());
		test.log(Status.SKIP, "Test Case is SKIPED : "+ result.getName());
		
	
	}
	public void onFinish(ITestContext context)
	{
		extent.flush();
	
	}
	
	

	
	
}
