package com.ui.tests;

import static com.constants.Browser.*;
import com.ui.pages.HomePage;
import static org.testng.Assert.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
    HomePage homePage;

    @BeforeMethod(description = "Load the home page of website")
    public void setup() {
        homePage  = new HomePage(CHROME);
    }
    @Test(description = "Verify if the user is able login with valid creds", groups = {"qa","sanity"})
    public void loginTest(){
        assertEquals(homePage.goToLoginPage().doLoginWith("worifog138@dwakm.com","password").getUserName(),"Rushi Patil");
    }
}
