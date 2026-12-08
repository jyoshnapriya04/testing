package genericUtitlites;


import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

	public class Listernersimplementation  implements ITestListener,ISuiteListener 
	{
		ExtentReports report;
		ExtentTest test;
		

		@Override
		public void onStart(ISuite suite) {
			System.out.println("-----Suit Execution Started-----");
			String date= new Date().toString().replaceAll(" ", "_").replaceAll(":", "-");
			ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+date+".html");
			spark.config().setDocumentTitle("Extent Report");
			spark.config().setReportName("Report");
			spark.config().setTheme(Theme.DARK);
			
			report=new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("OS","Windows 11");
			
			
		} 

		@Override
		public void onFinish(ISuite suite) {
			System.out.println("-----Suit Execution Finished-----");
			report.flush();
			
		}

		@Override
		public void onTestStart(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"---Execution Started------");
			 test=report.createTest(result.getMethod().getMethodName());
			 UtilityClassObject.setTest(test);
			 UtilityClassObject.getTest().log(Status.INFO, "---Execution Started------");
			
			
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"---Execution Successfull------");
			 UtilityClassObject.getTest().log(Status.PASS, "---Execution Success------");
			
		}

//		@Override
//		public void onTestFailure(ITestResult result) {
//			System.out.println(result.getMethod().getMethodName()+"---Execution Failed------");
//			 UtilityClassObject.getTest().log(Status.FAIL, "---Execution Fail------");
//			TakesScreenshot ts =(TakesScreenshot)UtilityClassObject.getDriver();
//			String src=ts.getScreenshotAs(OutputType.BASE64);
//			 UtilityClassObject.getTest().addScreenCaptureFromBase64String(src,result.getMethod().getMethodName());
//			 UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
//			
//		}
		@Override
		public void onTestFailure(ITestResult result) {

		    System.out.println("Execution Failed");
		    System.out.println("Original Test Error: " + result.getThrowable());
		    WebDriver driver = UtilityClassObject.getDriver();
		    System.out.println("Listener Driver: " + driver);
		    if (driver == null) {
		        System.out.println("WebDriver is NULL inside Listener!");
		        return;
		    }

		    TakesScreenshot ts = (TakesScreenshot) driver;
		    String src = ts.getScreenshotAs(OutputType.BASE64);
		    UtilityClassObject.getTest().addScreenCaptureFromBase64String(src, result.getMethod().getMethodName());
		    UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());
		}

		@Override
		public void onTestSkipped(ITestResult result) {
			System.out.println(result.getMethod().getMethodName()+"---Execution Skipped------");
			 UtilityClassObject.getTest().log(Status.SKIP, "---Execution Skipped------");
			
		}
		
		

	}
		
		

