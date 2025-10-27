package WebUI;

import Utils.Logutils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

import static  WebUI.Waitutils.*;


public class DropdownActions {

    private By locator;
    private String description;
    private Select dropdown;
    private WebDriver driver;

    public DropdownActions(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Set Locator for Dropdown Web Element
     * @param locator
     * @param description
     */
    public DropdownActions setLocator(By locator, String description) {
        this.locator = locator;
        this.description = description;
        this.dropdown = new Select(this.driver.findElement(locator));
        return this;
    }

    /**
     * Select By Text
     * @param text
     */
    public DropdownActions selectByText(String text) {
        Logutils.info("Selecting option "+text+" in dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        this.dropdown.selectByVisibleText(text);
        return this;
    }

    /**
     * Select By Text
     * @param value
     */
    public DropdownActions selectByValue(String value) {
        Logutils.info("Selecting option with value "+value+" in dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        this.dropdown.selectByValue(value);
        return this;
    }

    /**
     * Select By Index
     * @param index
     */
    public DropdownActions selectByIndex(int index) {
        Logutils.info("Selecting option with index "+index+" in dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        this.dropdown.selectByIndex(index);
        return this;
    }

    /**
     * Get All options from a dropdown.
     * @return
     */
    public List<String> getAllOptions() {
        Logutils.info("Get All the options from a dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        List<WebElement> dropDownOptions = this.dropdown.getOptions();
        List<String> options = new ArrayList<>();
        for (WebElement option : dropDownOptions) {
            options.add(option.getAttribute("Title"));
        }
        return options;
    }

    /**
     * Get Selected Option from a dropdown.
     * @return
     */
    public String getSelectedOption() {
        Logutils.info("Get Selected Option from a dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        return this.dropdown.getFirstSelectedOption().getAttribute("Title");
    }

    /**
     * Get All Selected Options
     * @return
     */
    public List<String> getAllSelectedOptions() {
        Logutils.info("Get All Selected Options from a dropdown "+this.description);
        waitForElementToBeVisible(this.locator);
        List<WebElement> selectedOptions = this.dropdown.getAllSelectedOptions();
        List<String> allSelectedOptions = new ArrayList<>();
        for (WebElement option : selectedOptions) {
            allSelectedOptions.add(option.getAttribute("Title"));
        }
        return allSelectedOptions;
    }
}
