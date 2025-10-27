package TestRunner;

import Constants.FrameworkConstants;
import DriverFactory.DriverInitiation;
import DriverFactory.DriverManager;
import Utils.Logutils;
import Utils.PropertyLoader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class BaseTest {

    @Parameters("BROWSER")
    @BeforeMethod
    public void setupBrowser(@Optional("CHROME") String browser) {
        Logutils.startTestCase("test1");
        WebDriver driver = DriverInitiation.setAndGetDriver(browser);
        driver.get(PropertyLoader.getProperty("appUrl"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(FrameworkConstants.IMPLICIT_WAIT));
    }

    @AfterMethod
    public void tearDownBrowser() {
        Logutils.endTestCase("test1", "passed");
        DriverManager.getInstance().quitDriver();
    }
}
