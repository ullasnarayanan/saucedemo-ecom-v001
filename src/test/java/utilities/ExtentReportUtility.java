package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;

import static base.BaseTest.getTimeStamp;

public class ExtentReportUtility implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extentReport;
    public ExtentTest extentTest;
    String reportName, reportDir;

    public void onStart(ITestContext context) {
        reportDir = System.getProperty("user.dir") + "/reports/";
        reportName = "SauceDemoWeb_TestReport-" + getTimeStamp() + ".html";

        sparkReporter = new ExtentSparkReporter(reportDir + reportName);
        sparkReporter.config().setDocumentTitle("Automation Test Report");
        sparkReporter.config().setReportName("Functional Testing - Oct 2025");
        extentReport = new ExtentReports();
        extentReport.attachReporter(sparkReporter);

        extentReport.setSystemInfo("System Name", "LocalHost");
        extentReport.setSystemInfo("Environment", "Test-QA");
        extentReport.setSystemInfo("QA Name", "Ullas Narayanan");
        extentReport.setSystemInfo("System Name", "Windows 10");
    }

    public void onFinish(ITestContext context) {
        extentReport.flush();
    }

/*    public void onTestStart(ITestResult result) {
    }*/

    public void onTestSuccess(ITestResult result) {
        extentTest = extentReport.createTest(result.getName());
        extentTest.log(Status.PASS, "Test Case : " + result.getName() + " is passed.");
    }

    public void onTestFailure(ITestResult result) {
        extentTest = extentReport.createTest(result.getName());
        extentTest.log(Status.FAIL, "Test Case : " + result.getName() + " is failed.");

        try{
            String imagePath = new BaseTest().captureScreenshot(result.getName());
            extentTest.addScreenCaptureFromPath(imagePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        extentTest = extentReport.createTest(result.getName());
        extentTest.log(Status.SKIP, "Test Case : " + result.getName() + " is skipped.");
    }



}
