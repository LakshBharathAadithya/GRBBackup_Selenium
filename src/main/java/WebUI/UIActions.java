package WebUI;

import DriverFactory.DriverManager;
import Utils.Logutils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static WebUI.Waitutils.*;

public class UIActions {

    private CheckboxActions checkboxActions;
    private DropdownActions dropdownActions;
    private EditBoxActions editBoxActions;
    private By locator;
    private String description;
    private WebElement element;
    private WebDriver driver;

    public UIActions() {
        this.driver = DriverManager.getInstance().getDriver();
        this.checkboxActions = new CheckboxActions(this.driver);
        this.dropdownActions = new DropdownActions(this.driver);
        this.editBoxActions = new EditBoxActions(this.driver);
    }

    private UIActions setElement(By locator,  String description) {
        this.locator = locator;
        this.description = description;
        this.element = this.driver.findElement(locator);
        return this;
    }

    public UIActions element(By locator,  String description){
        this.setElement(locator, description);
        return this;
    }



    /**
     * Set EditBox
     * @param by
     * @param description
     * @return
     */
    public EditBoxActions editBox(By by, String description) {
        return this.editBoxActions.setLocator(by, description);
    }

    /**
     * Set Checkbox
     * @param by
     * @param description
     * @return
     */
    public CheckboxActions checkbox(By by, String description) {
        return this.checkboxActions.setLocator(by, description);
    }

    /**
     * Set Dropdown
     * @param by
     * @param description
     * @return
     */
    public DropdownActions dropdown(By by, String description) {
        return this.dropdownActions.setLocator(by, description);
    }


    public UIActions click() {
        Logutils.info("Clicking on Element "+ this.description);
        Waitutils.waitForElementToBeClickable(this.locator);
        this.element.click();
        return this;
    }

    public UIActions doubleClick() {
        Logutils.info("Double-Clicking on Element "+ this.description);
        Waitutils.waitForElementToBeClickable(this.locator);
        Actions actions = new Actions(this.driver);
        actions.doubleClick(this.element).perform();
        return this;
    }

    public UIActions jsClick() {
        Logutils.info("Click on a WebElement JS"+ this.description);
        Waitutils.waitForElementToBeClickable(this.locator);
        JavascriptExecutor js = getJavaScriptExecutor();
        js.executeScript("arguments[0].scrollIntoView(true);", this.element);
        js.executeScript("arguments[0].click();", this.element);
        return this;
    }

    public UIActions scrollTo() {
        Logutils.info("Scrolling on Element "+ this.description);
        Waitutils.waitForElementToBeVisible(this.locator);
        JavascriptExecutor js = getJavaScriptExecutor();
        js.executeScript("arguments[0].scrollIntoView(true);", this.element);
        return this;
    }

    public UIActions hoverOn(){
        Logutils.info("Hover on Element "+this.description);
        Actions actions = new Actions(this.driver);
        actions.moveToElement(this.element).perform();
        return this;
    }


    public UIActions scrollTo(int X, int Y) {
        Logutils.info("Scrolling on Element "+ this.description);
        Waitutils.waitForElementToBeVisible(this.locator);
        JavascriptExecutor js = getJavaScriptExecutor();
        js.executeScript("window.scrollTo(" + X + "," + Y + ");;", this.element);
        return this;
    }

    public boolean isDisplayed() {
        Waitutils.waitForElementToBeVisible(this.locator);
        return this.element.isDisplayed();
    }

    public boolean isEnabled() {
        Waitutils.waitForElementToBeClickable(this.locator);
        return this.element.isEnabled();
    }

    public String getAttribute(String attributeName) {
        return this.element.getAttribute(attributeName);
    }

    public UIActions clear() {
        this.element.clear();
        return this;
    }

    public String getText() {
        return this.element.getText();
    }

    public UIActions waitForPageLoad() {
        Waitutils.waitForPageLoad();
        return this;
    }

    public UIActions waitForElementToBeClickable() {
        Waitutils.waitForElementToBeClickable(this.locator);
        return this;
    }

    public UIActions waitForElementToBeVisible() {
        Waitutils.waitForElementToBeVisible(this.locator);
        return this;
    }


}
