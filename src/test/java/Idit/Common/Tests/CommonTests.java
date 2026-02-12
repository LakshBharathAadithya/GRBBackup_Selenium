package Idit.Common.Tests;

import Idit.Common.Pages.HomePage;
import Idit.Common.Pages.LoginPage;
import Idit.Common.Utils.CommonPage;
import TestRunner.BaseTest;
import Utils.PropertyLoader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CommonTests extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;
    private CommonPage commonPage;

    @BeforeMethod
    public void initialisePages() {
        this.loginPage = new LoginPage();
        this.homePage = new HomePage();
        this.commonPage = new CommonPage();
    }

    @Test
    public void addSleevelessDress() {
        this.loginPage.login();
        this.homePage.verifyHomePage();
        this.homePage.verifyCategoryList(new String[]{"WOMEN", "MEN", "KIDS"});
        this.homePage.selectCategory("Women", "Dress");
        this.homePage.verifyCategoryProductsDisplayed("WOMEN");
        this.homePage.addWomanDressToCart("sleeveless");
    }
}
