package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.KPAddPropertyPage;
import page.KPHomePage;
import page.KPLoginPage;

public class KPBaseClass {

    public static WebDriver driver;
    public KPHomePage hp;
    public KPLoginPage lp;
    public KPAddPropertyPage ap;

    public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public static ExtentReports extent;
    
    @BeforeTest
    public void setUp() {
    	
    	reporter = new ExtentSparkReporter("./Reports/myreport1.html");
    	reporter.config().setDocumentTitle("Automationreport");
    	reporter.config().setReportName("functional test");
    	reporter.config().setTheme(Theme.DARK);
    	extent = new ExtentReports();
    	extent.attachReporter(reporter);
    	extent.setSystemInfo("hostname", "localhost");
    	extent.setSystemInfo("os", "windows10");
    	extent.setSystemInfo("testername", "Acquinah");
    	extent.setSystemInfo("Browser Name", "chrome");
    	
    	driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/member/login/");
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void method() 
    {
        lp = new KPLoginPage(driver);
        hp = new KPHomePage(driver);
        ap = new KPAddPropertyPage(driver);
    }
    
    @AfterTest
    public void teardown()
    {
        extent.flush();
        driver.quit();
    }

    @AfterMethod
    public void browserclose(ITestResult result) throws IOException
    {
        if(result.getStatus()==ITestResult.FAILURE)
        {
            test.log(Status.FAIL, "test case failed is"+result.getName());
            test.log(Status.FAIL, "test case failed is"+result.getThrowable());
        }
        else if(result.getStatus()==ITestResult.SKIP)
        {
            test.log(Status.SKIP, "test case skipped is"+result.getName());
        }
        else if(result.getStatus()==ITestResult.SUCCESS)
        {
            test.log(Status.PASS, "test case Passed is"+result.getName());
        }
    }

}   
