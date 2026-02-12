package Idit.Common.Pages;

import Exceptions.FrameworkException;
import Idit.Common.Constants.CommonConstants;
import Idit.Common.Utils.CommonPage;
import Idit.Common.Utils.CommonUtils;
import Idit.Common.Utils.StringUtils;
import WebUI.UIActions;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.awt.*;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public class HomePage {

    private final  UIActions actions;
    public HomePage() {
        this.actions = new UIActions();
    }

    public static final String HOME_PAGE_BUTTON = "//a[text()=' Home']";
    public static final String CATEGORY_LIST = "//div[@id='accordian']//h4/a";
    public static final String MAIN_CATEGORY = "//div[@id='accordian']//a[contains(@href,'{0}')]";
    public static final String CATEGORY_TOPS = "//div[@id='Women']//a[contains(@href,'2')]";
    public static final String CATEGORY_DRESS = "//div[@id='Women']//a[contains(@href,'1')]";
    public static final String CATEGORY_TSHIRTS = "//div[@id='Men']//a[contains(@href,'3')]";
    public static final String CATEGORY_JEANS = "//div[@id='Men']//a[contains(@href,'6')]";
    public static final String CATEGORY_KID_DRESS = "//div[@id='Kids']//a[contains(@href,'4')]";
    public static final String CATEGORY_KID_TOPS_SHIRTS = "//div[@id='Kids']//a[contains(@href,'5')]";
    public static final String CATEGORY_SAREE = "//div[@id='Women']//a[contains(@href,'7')]";
    public static final String CATEGORY_PRODUCTS_DISPLAYED = "//h2[@class='title text-center']";
    public static final String SLEEVELESS_DRESS = "(//a[text()='View Product'])[1]";
    public static final String STYLISH_ADDRESS = "(//a[text()='View Product'])[2]";
    public static final String ROSE_PINK_EMBROIDERED_MAXI_DRESS = "(//a[text()='View Product'])[3]";
    public static final String ADD_TO_CART_BUTTON = "//button[normalize-space()='Add to cart']";
    public static final String CONTINUE_SHOPPING_BUTTON = "//div[@class='modal-content']//button[contains(@class,'btn-success')]";


    public void verifyHomePage() {
        String styleAttribute = this.actions.element(By.xpath(HOME_PAGE_BUTTON), CommonConstants.HOME_PAGE).getAttribute(CommonConstants.STYLE);
        String actualColor = CommonUtils.extractTestUsingRegex(styleAttribute, "color:\\s*([^;]+)");
        System.out.println(String.format("Actual color: %s", actualColor));
        Assert.assertEquals(actualColor.toLowerCase(), CommonConstants.ORANGE_COLOR.toLowerCase());
    }

    public void verifyCategoryList(String[] expectedCategoriesList){
        List<String> actualCateGoriesList = this.actions.element(By.xpath(CATEGORY_LIST), CommonConstants.CATEGORIES).getAllTextContents();
        CommonUtils.compareStringArrays(actualCateGoriesList.toArray(String[]:: new), expectedCategoriesList);
    }

    public void selectCategory(String mainCategory, String subCategory) {
        this.actions.waitForAdsToDisappear(By.cssSelector(CommonConstants.IFRAMES));
        this.actions.element(By.xpath(StringUtils.formatString(MAIN_CATEGORY, mainCategory)), mainCategory).click();
        if (mainCategory.equalsIgnoreCase("women") && subCategory.equalsIgnoreCase("dress")) {
            this.actions.element(By.xpath(CATEGORY_DRESS), subCategory).click();
        } else if (mainCategory.equalsIgnoreCase("women") && subCategory.equalsIgnoreCase("tops")) {
            this.actions.element(By.xpath(CATEGORY_TOPS), subCategory).click();
        } else if (mainCategory.equalsIgnoreCase("women") && subCategory.equalsIgnoreCase("saree")) {
            this.actions.element(By.xpath(CATEGORY_SAREE), subCategory).click();
        } else if  (mainCategory.equalsIgnoreCase("Men") && subCategory.equalsIgnoreCase("Tshirts")) {
            this.actions.element(By.xpath(CATEGORY_TSHIRTS), subCategory).click();
        } else if (mainCategory.equalsIgnoreCase("Men") && subCategory.equalsIgnoreCase("jeans")) {
            this.actions.element(By.xpath(CATEGORY_JEANS), subCategory).click();
        } else if (mainCategory.equalsIgnoreCase("Kids") && subCategory.equalsIgnoreCase("Dress")) {
            this.actions.element(By.xpath(CATEGORY_KID_DRESS), subCategory).click();
        } else if (mainCategory.equalsIgnoreCase("Kids") && subCategory.equalsIgnoreCase("tops and shirts")) {
            this.actions.element(By.xpath(CATEGORY_KID_TOPS_SHIRTS), subCategory).click();
        } else {
            throw new FrameworkException("Category" + mainCategory + " and SubCategory" + subCategory + " is not valid");
        }
    }

    public void verifyCategoryProductsDisplayed(String expectedCategory) {
        this.actions.waitForPageLoad();
        String actualCategory = this.actions.element(By.xpath(CATEGORY_PRODUCTS_DISPLAYED), "").getText();
        System.out.println("Actual category: " + actualCategory);
        Assert.assertTrue(actualCategory.contains(expectedCategory), expectedCategory);
    }


    public void addWomanDressToCart(String dressType){
        CommonPage.removeAdIframes();
        this.actions.waitForAdsToDisappear(By.cssSelector(CommonConstants.IFRAMES));
        switch (dressType.toLowerCase()){
            case "sleeveless":
                this.actions.element(By.xpath(SLEEVELESS_DRESS), dressType+" - view product").waitForElementToBeVisible();
                this.actions.element(By.xpath(SLEEVELESS_DRESS), dressType+" - view product").jsClick();
                break;
            case "tops":
                this.actions.element(By.xpath(STYLISH_ADDRESS), dressType+" - view product").waitForElementToBeVisible();
                this.actions.element(By.xpath(STYLISH_ADDRESS), dressType+" - view product").jsClick();
                break;
            case "rosePinkEmbroideredMaxiDress":
                this.actions.element(By.xpath(ROSE_PINK_EMBROIDERED_MAXI_DRESS), dressType+" - view product").waitForElementToBeVisible();
                this.actions.element(By.xpath(ROSE_PINK_EMBROIDERED_MAXI_DRESS), dressType+" - view product").jsClick();
                break;
            default:
                throw new FrameworkException("Invalid dress type");
        }
        this.actions.waitForPageLoad();
        this.actions.element(By.xpath(ADD_TO_CART_BUTTON), "").waitForElementToBeVisible();
        this.actions.element(By.xpath(ADD_TO_CART_BUTTON), "").click();
        this.actions.element(By.xpath(CONTINUE_SHOPPING_BUTTON), "").waitForElementToBeVisible();
        this.actions.element(By.xpath(CONTINUE_SHOPPING_BUTTON), "").click();
    }
}
