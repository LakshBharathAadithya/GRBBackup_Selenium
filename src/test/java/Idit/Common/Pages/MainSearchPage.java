package Idit.Common.Pages;

import Idit.Common.Constants.CommonConstants;
import WebUI.UIActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class MainSearchPage {

    private UIActions actions;
    public MainSearchPage() {
        this.actions = new UIActions();
    }

    public static final By NEW_MAIN_MENU_BUTTON = By.id("NewMainMenu");

    public void isLoginSuccessFully() {
        this.actions.waitForPageLoad();
        this.actions.element(NEW_MAIN_MENU_BUTTON, CommonConstants.NEW).waitForElementToBeVisible();
        boolean isVisible = this.actions.element(NEW_MAIN_MENU_BUTTON, CommonConstants.NEW).isDisplayed();
        Assert.assertTrue(isVisible, "New Main Menu Button is Not displayed, Login is Unsuccesfull");
    }
}
