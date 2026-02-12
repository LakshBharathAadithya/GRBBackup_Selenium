package Utils;

import Constants.FrameworkConstants;
import DriverFactory.DriverManager;
import Exceptions.FrameworkException;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;

public class ExtentReportManager {

    private static ExtentReports extentReports;
    private static String link = "";

    public static void initReports(){
        if (Objects.isNull(extentReports)){
            extentReports = new ExtentReports();

            if (FrameworkConstants.OVERRIDE_REPORTS.trim().equalsIgnoreCase("yes")) {
                Logutils.info("OVERRIDE EXTENT REPORTS = "+ FrameworkConstants.OVERRIDE_REPORTS);
                link = FrameworkConstants.EXTENT_REPORT_FOLDER+ File.separator+
                        DateUtils.getCurrentDateTimeCustom("_") + "_" + FrameworkConstants.EXTENT_REPORT_FILE_NAME;
                Logutils.info("Link to Extent Reports: "+link);
            } else {
                link = FrameworkConstants.EXTENT_REPORT_FOLDER+ File.separator+FrameworkConstants.EXTENT_REPORT_FILE_NAME;
                Logutils.info("Link to Extent Reports: "+link);
            }

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(link);
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("Automation Practice Report");
            sparkReporter.config().setReportName("Automation Practice Report");
            extentReports.attachReporter(sparkReporter);
        }
    }

    public static void flushReports(){
        if (Objects.nonNull(extentReports)){
            extentReports.flush();
        }
        ExtentTestManager.unload();
        openReports(link);
    }

    public static void openReports(String linkReport) {
        if (FrameworkConstants.OPEN_REPORTS_AFTER_EXECUTION.trim().equalsIgnoreCase("YES")) {
            try {
                Desktop.getDesktop().browse(new File(linkReport).toURI());
            } catch (FileNotFoundException fileNotFoundException) {
                throw new FrameworkException("Extent Report file you are trying to reach is not found", fileNotFoundException.fillInStackTrace());
            } catch (IOException ioException) {
                throw new FrameworkException("Extent Report file you are trying to reach got IOException while reading the file", ioException.fillInStackTrace());
            }
        }
    }

    public static void createTest(String testcaseName){
        ExtentTestManager.setExtentTest(extentReports.createTest(testcaseName));
    }

    public static void closeTest(String testcaseName){
        extentReports.removeTest(testcaseName);
    }


    /**
     * Add Screenshot to the report with test case status log
     * @param status
     */
    public static void addScreenShot(Status status){
        String base64Image = "data:image/png;base64,"+ ((TakesScreenshot) DriverManager.getInstance().getDriver()).getScreenshotAs(OutputType.BASE64);
        ExtentTestManager.getExtentTest().log(status, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Image).build());
    }

    /**
     * Add Screenshot to the report
     */
    public static void addScreenShot() {
        String base64Image = "data:image/png;base64,"+ ((TakesScreenshot) DriverManager.getInstance().getDriver()).getScreenshotAs(OutputType.BASE64);
        ExtentTestManager.getExtentTest().log(Status.INFO, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Image).build());
    }

    public static void logMessage(String message){
        ExtentTestManager.getExtentTest().log(Status.INFO, message);
    }

    public static void logMessage(Status status, String message){
        ExtentTestManager.getExtentTest().log(status, message);
    }

    public static void pass(String message){
        ExtentTestManager.getExtentTest().pass(message);
    }

    public static void fail(String message){
        ExtentTestManager.getExtentTest().fail(message);
    }

    public static void skip(String message){
        ExtentTestManager.getExtentTest().skip(message);
    }

    public static void info(String message){
        ExtentTestManager.getExtentTest().info(message);
    }

    public static void warning(String message){
        ExtentTestManager.getExtentTest().log(Status.WARNING, message);
    }
}
