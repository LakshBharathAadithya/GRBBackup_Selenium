package Idit.Common.Pages;

import Idit.Common.Constants.CommonConstants;
import WebUI.UIActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    public UIActions actions;
    public LoginPage() {
        this.actions = new UIActions();
    }
    public static final By USERNAME_TEXTBOX = By.cssSelector("[id='UserName']");
    public static final By PASSWORD_TEXTBOX = By.cssSelector("[id='Password']");
    public static final By LOGIN_BUTTON = By.id("Login");

    public void login(String username, String password) {
        this.actions.editBox(USERNAME_TEXTBOX, CommonConstants.USERNAME).fillText(username);
        this.actions.editBox(PASSWORD_TEXTBOX, CommonConstants.PASSWORD).fillText(password);
        this.actions.element(LOGIN_BUTTON, CommonConstants.LOGIN).click();
    }
}
