package com.ui.pages;

import com.constants.Browser;
import static com.constants.Env.*;
import com.utility.BrowserUtility;
import static com.utility.PropertiesUtil.*;

import com.utility.JSONUtility;
import org.openqa.selenium.By;

public final class HomePage extends BrowserUtility {
    /// ----- Page Object Design Pattern -----
    private static final By SIGN_IN_LINK_LOCATOR = By.xpath("//a[contains(text(),\"Sign in\")]");

    public HomePage(Browser browserName) {
        super(browserName);
        //goToWebSite(redProperty(QA,"URL"));
        goToWebSite(JSONUtility.readJson(QA));
    }

    public LoginPage goToLoginPage(){
        clickOn(SIGN_IN_LINK_LOCATOR);
        LoginPage loginpage = new LoginPage(getDriver());
        return loginpage;
    }

}
