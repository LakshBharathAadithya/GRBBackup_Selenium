package Idit.Common.Pages;

import Idit.Common.Constants.CommonConstants;
import Utils.PropertyLoader;
import WebUI.UIActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    public UIActions actions;
    public LoginPage() {
        this.actions = new UIActions();
    }
    public static final String USERNAME_TEXTBOX = "[data-qa='login-email']";
    public static final String PASSWORD_TEXTBOX = "[data-qa='login-password']";
    public static final String LOGIN_BUTTON = "[data-qa='login-button']";

    public void login() {
        String username = PropertyLoader.getProperty("USERNAME");
        String password = PropertyLoader.getProperty("PASSWORD");
        this.actions.editBox(By.cssSelector(USERNAME_TEXTBOX), CommonConstants.USERNAME).fillText(username);
        this.actions.editBox(By.cssSelector(PASSWORD_TEXTBOX), CommonConstants.PASSWORD).fillText(password);
        this.actions.element(By.cssSelector(LOGIN_BUTTON), CommonConstants.LOGIN).click();
        this.actions.waitForPageLoad();
    }
}
