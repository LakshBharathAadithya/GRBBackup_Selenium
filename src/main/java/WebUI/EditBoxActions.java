package WebUI;

import Utils.Logutils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static WebUI.Waitutils.*;

public class EditBoxActions {

    private By locator;
    private String description;
    private WebElement element;
    private WebDriver driver;

    protected EditBoxActions(WebDriver driver) {
        this.driver = driver;
    }


    /**
     * Set the Locator and Description of an Element
     * @param locator
     * @param description
     */
    public EditBoxActions setLocator(By locator, String description) {
        this.locator = locator;
        this.description = description;
        this.element = this.driver.findElement(locator);
        return this;
    }

    /**
     * Enter Text in Textbox (Clears Existing text in Textbox Before entering)
     * @param text - pass the text
     */
    public EditBoxActions fillText(String text) {
        Logutils.info("Entering text "+text+" on the edit box "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.clear();
        this.element.sendKeys(text);
        return this;
    }
    /**
     * Enter Text in Textbox(Clears the existing text and then fill it)
     * @param text - pass the text
     */
    public EditBoxActions fillText(String text, Keys keys) {
        Logutils.info("Entering text "+text+" on the edit box "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.clear();
        this.element.sendKeys(text, keys);
        return this;
    }

    /**
     * Enter Text in Textbox(Clears the existing text and then fill it)
     * @param keys - pass the Key
     */
    public EditBoxActions fillText(Keys keys) {
        Logutils.info("Press key "+ keys.name()+" on element  "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.sendKeys(keys);
        return this;
    }

    /**
     * Type the text value in Editbox
     * @param text
     */
    public EditBoxActions typeText(String text) {
        Logutils.info("Entering text "+text+" on the edit box "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.sendKeys(text);
        return this;
    }

    /**
     * Fill text and clicks on Tab()
     * @param text
     */
    public EditBoxActions typeText(String text, Keys keys) {
        Logutils.info("Type the  "+text+" on the edit box "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.sendKeys(text, keys);
        return this;
    }

    /**
     * Clears the existing text from a textbox
     * @return
     */
    public EditBoxActions clearText() {
        Logutils.info("Clear the text from a edit box "+this.description);
        waitForElementToBeClickable(this.locator);
        this.element.clear();
        return this;
    }
}
