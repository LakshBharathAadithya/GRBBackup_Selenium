package DriverFactory;

import org.openqa.selenium.WebDriver;

public class DriverInitiation {


    public static WebDriver setAndGetDriver(String browserName){
        WebDriver driver = BrowserFactory.valueOf(browserName.toUpperCase()).createDriver();
        DriverManager.getInstance().setDriver(driver);
        driver = DriverManager.getInstance().getDriver();
        System.out.println("driver Info "+ driver);
        return driver;
    }
}
