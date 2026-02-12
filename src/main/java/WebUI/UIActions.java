package WebUI;

import DriverFactory.DriverManager;
import Utils.Logutils;
import lombok.extern.java.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Wait;

import java.util.List;
import java.util.stream.Collectors;

import static WebUI.Waitutils.*;

public class UIActions {

    private CheckboxActions checkboxActions;
    private DropdownActions dropdownActions;
    private EditBoxActions editBoxActions;
    private By locator;
    private String description;
    private WebElement element;
    private WebDriver driver;
    private List<WebElement> webElements;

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
        this.webElements = this.element.findElements(locator);
        return this;
    }

    public UIActions element(By locator,  String description){
        Waitutils.waitUntilJsQueryLoad();
        Waitutils.waitForElementToBeVisible(locator);
        this.setElement(locator, description);
        return this;
    }

    public WebElement getElement(By locator,  String description) {
        Waitutils.waitUntilJsQueryLoad();
        Waitutils.waitForElementToBeVisible(locator);
        this.setElement(locator, description);
        return this.element;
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
        Waitutils.waitForElementToBeClickable(this.locator);
        Logutils.info("Clicking on Element "+ this.description);
        this.element.click();
        return this;
    }

    public UIActions doubleClick() {
        Waitutils.waitForElementToBeClickable(this.locator);
        Logutils.info("Double-Clicking on Element "+ this.description);
        Actions actions = new Actions(this.driver);
        actions.doubleClick(this.element).perform();
        return this;
    }

    public UIActions jsClick() {
        Waitutils.waitForElementToBeClickable(this.locator);
        Logutils.info("Click on a WebElement JS"+ this.description);
        JavascriptExecutor js = getJavaScriptExecutor();
        js.executeScript("arguments[0].scrollIntoView(true);", this.element);
        js.executeScript("arguments[0].click();", this.element);
        return this;
    }

    public UIActions scrollTo() {
        Waitutils.waitForElementToBeVisible(this.locator);
        Logutils.info("Scrolling on Element "+ this.description);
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
        Waitutils.waitForElementToBeVisible(this.locator);
        Logutils.info("Scrolling on Element "+ this.description);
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
        Logutils.info("Getting an attribute " + attributeName +" from an Element "+ this.description);
        Waitutils.waitUntilJsQueryLoad();
        Waitutils.waitForElementToBeVisible(this.locator);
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
        Logutils.info("Waiting for Page Load to Complete");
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

    public List<String> getAllTextContents() {
        return this.webElements
                .stream()
                .map(e -> e.getAttribute("textContent").trim())
                .toList();
    }

    public void waitForAdsToDisappear(By locator) {
        Logutils.info("Waiting for Element to be Invisible"+ this.description);
        Waitutils.waitForInvisibleOfElement(locator);
    }

    public UIActions ScrollIntoElement() {
        Logutils.info("Scrolling on Element "+ this.description);
        JavascriptExecutor js = Waitutils.getJavaScriptExecutor();
        js.executeScript("arguments[0].scrollIntoView(true);", this.element);
        return this;
    }

    public UIActions highlightElement(){
        Logutils.info("Highlighting Element "+ this.description);
        JavascriptExecutor js = Waitutils.getJavaScriptExecutor();
        js.executeScript("arguments[0].style.border='3px solid red';", this.element);
        return this;
    }

    public String getTextJS() {
        Logutils.info("Getting text using js of an element "+ this.description);
        JavascriptExecutor js = Waitutils.getJavaScriptExecutor();
        return  (String)js.executeScript("return arguments[0].innerText;", this.element);
    }


}
