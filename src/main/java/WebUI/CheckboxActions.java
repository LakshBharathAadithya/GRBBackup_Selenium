package WebUI;

import Utils.Logutils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static WebUI.Waitutils.*;

public class CheckboxActions {

    private By locator;
    private String description;
    private WebElement element;
    private WebDriver driver;

    public CheckboxActions(WebDriver driver) {
        this.driver = driver;
    }

    public CheckboxActions setLocator(By locator,  String description) {
        this.locator = locator;
        this.description = description;
        this.element = this.driver.findElement(locator);
        return this;
    }

    /**
     * Check the checkbox
     */
    public CheckboxActions check() {
        Logutils.info("Clicking on Checkbox "+ this.description);
        waitForElementToBeClickable(this.locator);
        boolean ischecked = this.element.isSelected();
        if (!ischecked) {
            this.element.click();
        }
        return this;
    }

    /**
     * Un Check Checkbox
     */
    public CheckboxActions unCheck() {
        Logutils.info("Unchecking on Checkbox "+ this.description);
        waitForElementToBeClickable(this.locator);
        boolean ischecked = this.element.isSelected();
        if (ischecked) {
            this.element.click();
        }
        return this;
    }

    /**
     * Get Checkbox status
     * @return
     */
    public boolean getCheckBoxStatus(){
        Logutils.info("Get the Checkbox Status "+this.description);
        waitForElementToBeClickable(this.locator);
        return this.element.isSelected();
    }
}
