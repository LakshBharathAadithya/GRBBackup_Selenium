package WebUI;

import Constants.FrameworkConstants;
import DriverFactory.DriverManager;
import Utils.Logutils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Waitutils {

    public static WebDriver getDriver() {
        return DriverManager.getInstance().getDriver();
    }


    public static void waitForPageLoad() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(FrameworkConstants.WAIT_PAGE_LOADED));
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).
                        executeScript("return document.readyState")
                        .toString().equals("complete");
            }
        };
        boolean jsReady = js.executeScript("return document.readyState").toString().equals("complete");
        if (!jsReady) {
            try {
                wait.until(jsLoad);
            } catch (Throwable error) {
                Logutils.info("Timeout waiting for Page Load Request to Complete", error);
            }
        }
    }

    public static void waitForPageLoad( int timeOut) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeOut));
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        ExpectedCondition<Boolean> jsLoad = new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).
                        executeScript("return document.readyState")
                        .toString().equals("complete");
            }
        };
        boolean jsReady = js.executeScript("return document.readyState").toString().equals("complete");
        if (!jsReady) {
            try {
                wait.until(jsLoad);
            } catch (Throwable error) {
                error.printStackTrace();
            }
        }
    }

    public static void sleep(double seconds) {
        try {
            Thread.sleep((long) (seconds * 1000));
        } catch (InterruptedException e) {
            Logutils.error(e.getMessage());
        }
    }

    /**
     * Wait till page loads completely
     */
    public static void smartWait() {
        if (FrameworkConstants.ACTIVE_PAGE_LOADED.trim().equalsIgnoreCase("true")) {
            waitForPageLoad();
        }
        if (FrameworkConstants.WAIT_SLEEP_STEP > 0) {
            sleep(FrameworkConstants.WAIT_SLEEP_STEP);
        }
    }

    /**
     * Wait for an Element to be clickable
     *
     * @param by
     * @return
     */
    public static WebElement waitForElementToBeClickable(By by) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
            return wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Throwable error) {
            Logutils.error("❌ Timeout for waiting for an element to be clickable " + by.toString(), error);
        }
        return null;
    }

    /**
     * Wait for element to be clickable with given time.
     *
     * @param by
     * @param timeout
     * @return
     */
    public static WebElement waitForElementToBeClickable(By by, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Throwable error) {
            Logutils.error("❌ Timeout for waiting for an element to be clickable" + by.toString());
        }
        return null;
    }

    /**
     * Wait for an element till visible with timeout defined in properties file
     *
     * @param by
     * @return
     */
    public static WebElement waitForElementToBeVisible(By by) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Throwable error) {
            Logutils.error("❌ Timeout for waiting for an element to be clickable" + by.toString());
        }
        return null;
    }

    /**
     * Wait for an element to visible with timeout given by user.
     *
     * @param by
     * @param timeout
     * @return
     */
    public static WebElement waitForElementToBeVisible(By by, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Throwable error) {
            Logutils.error("❌ Timeout for waiting for an element to be clickable" + by.toString());
        }
        return null;
    }

    /**
     * Checks the element is visible within time mentioned in explicit wait time in properties file.
     *
     * @param by
     * @return
     */
    public static boolean isElementVisible(By by) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        } catch (Throwable error) {
            Logutils.error("❌ The element with locator " + by.toString() + " is not visible");
            return false;
        }
    }

    /**
     * Checks the element is visible within time.
     *
     * @param by
     * @return
     */
    public static boolean isElementVisible(By by, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        } catch (Throwable error) {
            Logutils.error("❌ The element with locator " + by.toString() + " is not visible");
            return false;
        }
    }

    /**
     * call Javascript
     * @param js
     * @return
     */
    public static Object callJs(String js) {
        return ((JavascriptExecutor) getDriver()).executeScript(js);
    }

    /**
     * Wait for until JS query to load
     */
    public static void waitUntilJsQueryLoad() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(FrameworkConstants.EXPLICIT_WAIT));
        ExpectedCondition<Boolean>jqueryLoad = new ExpectedCondition<Boolean>() {
            @Override
            public Boolean apply( WebDriver driver) {
                return(Boolean) callJs("return (window.jQuery != null && window.jQuery != undefined);");
            }
        };
        try {
            wait.until(jqueryLoad);
        } catch (TimeoutException e) {
            Logutils.info("Wait For Ajax to finish timed out", e);
        }
    }
    /**
     //     * Get the javascript executor
     //     *
     //     * @return
     //     */
    public static JavascriptExecutor getJavaScriptExecutor() {
        return (JavascriptExecutor) getDriver();
    }

//    /**
//     * Set Window Size
//     *
//     * @param widthPixel
//     * @param heightPixel
//     */
//    public static void setWindowSize(int widthPixel, int heightPixel) {
//        getDriver().manage().window().setSize(new Dimension(widthPixel, heightPixel));
//    }
//
//    /**
//     * Maximize the window
//     */
//    public static void maximizeWindow() {
//        getDriver().manage().window().maximize();
//    }
//
//    /**
//     * Get the javascript executor
//     *
//     * @return
//     */
//    public static JavascriptExecutor getJavaScriptExecutor() {
//        return (JavascriptExecutor) getDriver();
//    }
//
//    /**
//     * Get Web Element
//     *
//     * @param by
//     * @return
//     */
//    public static WebElement getWebElement(By by) {
//        return getDriver().findElement(by);
//    }
//
//    /**
//     * Get list of Web Elements found on Web page for same locator
//     *
//     * @param by
//     * @return
//     */
//    public List<WebElement> getWebElements(By by) {
//        return this.driver.findElements(by);
//    }
//
//    /**
//     * Get Page Title
//     *
//     * @return
//     */
//    public String getPageTitle() {
//        this.smartWait();
//        String title = this.driver.getTitle();
//        Logutils.info("Tile of Page is :" + title);
//        return title;
//    }
//
//    /**
//     * Verify Page Title
//     *
//     * @param expectedTitle
//     * @return
//     */
//    public  boolean verifyPageTitle(String expectedTitle) {
//        smartWait();
//        String actualTitle = getPageTitle();
//        return expectedTitle.equals(actualTitle);
//    }

}
