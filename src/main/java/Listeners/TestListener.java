package Listeners;

import Utils.ExtentReportManager;
import Utils.Logutils;
import com.aventstack.extentreports.Status;
import org.testng.*;

public class TestListener implements ITestListener, ISuiteListener, IInvokedMethodListener {

    static int count_totalTcs;
    static int count_passedTcs;
    static int count_failedTcs;
    static int count_skippedTcs;

    public TestListener() {

    }

    public String getTestName(ITestResult result) {
        return result.getTestName() != null ? result.getTestName() : result.getMethod().getConstructorOrMethod().getName();
    }

    @Override
    public void onStart(ISuite suite) {
        Logutils.info("********* RUN STARTED *********");
        Logutils.info("------- INSTALLING CONFIGURATION DATA -------");
        ExtentReportManager.initReports();
        Logutils.info("------- INSTALLED CONFIGURATION DATA -------");
        Logutils.info("====> Starting Suite "+suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        Logutils.info("********* RUN FINISHED *********");
        Logutils.info("====> Ending suite "+suite.getName());
        ExtentReportManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result) {
        Logutils.info("Test Case: "+getTestName(result)+" Started");
        count_totalTcs = count_totalTcs + 1;
        ExtentReportManager.createTest(result.getMethod().getMethodName());
        ExtentReportManager.info(System.getProperty("os.name"));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Logutils.info("Test Case: "+getTestName(result)+" Passed");
        count_passedTcs = count_passedTcs + 1;
        ExtentReportManager.logMessage(Status.PASS, "Test Case:  "+getTestName(result)+" Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Logutils.info("Test Case: "+getTestName(result)+" Failed");
        count_failedTcs = count_failedTcs + 1;
        ExtentReportManager.logMessage(Status.FAIL, "Test Case: "+getTestName(result)+" Failed");
    }
}
