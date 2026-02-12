package Idit.Common.Utils;

import WebUI.UIActions;
import WebUI.Waitutils;
import org.openqa.selenium.By;

public class CommonPage {

    private UIActions actions;
    public CommonPage(){
        this.actions = new UIActions();
    }

    public static String COMMON_TAB = "//div[@class='shop-menu pull-right']//a[contains(text(), '{0}')]";

    public void clickOnSpecificTab(String tabName){
        this.actions.element(By.xpath(StringUtils.formatString(COMMON_TAB, tabName)), "").waitForElementToBeVisible();
        this.actions.element(By.xpath(StringUtils.formatString(COMMON_TAB, tabName)), "").click();
    }

    public static void removeAdIframes() {
        Waitutils.getJavaScriptExecutor().executeScript(
                "document.querySelectorAll('iframe[id^=\"aSwift_\"]').forEach(e => e.remove())");
    }


}
