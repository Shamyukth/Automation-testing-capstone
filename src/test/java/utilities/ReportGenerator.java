package utilities;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

public class ReportGenerator {
	public static ExtentReports extent;
    public static ExtentTest test;  

    @BeforeSuite
    public void beforeSuite() 
    {
        extent = new ExtentReports("C:\\Selenium demo\\DEMOWEBSHOP_CAPSTONE\\TestReports\\reports.html", true);
    }

    @AfterSuite
    public void afterSuite() 
    {
        extent.flush(); 
        extent.close(); 
    }

   public static void test(String testName, LogStatus status, String message)
   {
	   test = extent.startTest(testName);
	   test.log(status, message);
	   extent.endTest(test);
   }
}