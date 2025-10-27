package DriverFactory;

import org.openqa.selenium.WebDriver;


public class DriverManager {

    private static DriverManager driverManagerInstance = null;
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
    private DriverManager() {}

    public synchronized void setDriver(WebDriver driver) {
        DriverManager.driver.set(driver);
    }

    public synchronized WebDriver getDriver() {
        if(driver.get()== null) {
            throw new IllegalStateException("Driver Should not be null");
        }
        return driver.get();
    }

    public synchronized void quitDriver(){
        if(DriverManager.getInstance().getDriver() != null){
            DriverManager.getInstance().getDriver().quit();
        }
    }

    public static DriverManager getInstance() {
        if (driverManagerInstance == null ) {
            synchronized (DriverManager.class) {
                if (driverManagerInstance == null){
                    driverManagerInstance = new DriverManager();
                }
            }
        }
        return driverManagerInstance;
    }
}
