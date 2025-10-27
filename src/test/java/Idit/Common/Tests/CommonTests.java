package Idit.Common.Tests;

import DriverFactory.DriverManager;
import Idit.Common.Pages.LoginPage;
import TestRunner.BaseTest;
import Utils.PropertyLoader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class CommonTests extends BaseTest {

    LoginPage loginPage;


    @Test
    public void loginTest() {
        loginPage = new LoginPage();
        String userName = PropertyLoader.getProperty("userName");
        String password = PropertyLoader.getProperty("passWord");
        loginPage.login(userName, password);
    }
}
