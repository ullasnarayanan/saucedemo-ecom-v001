package tests;

import base.BaseTestDD;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import utilities.DataProviders;

public class NC_LoginDataDriven extends BaseTestDD {
    LoginPage loginPage;
    ProductsPage productsPage;


    @Test(priority = 1, dataProvider = "loginDataProvider",dataProviderClass = DataProviders.class)
    void verifyValidLogin(String username, String pwd, Boolean isValidUser) {
        loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(pwd);
        loginPage.enterPassword(pwd);
        loginPage.clickLogin();
        productsPage = new ProductsPage(driver);
        if(isValidUser) {
            productsPage = new ProductsPage(driver);
            Assert.assertTrue(productsPage.isPageLoaded(), "Products page is not loaded for valid login");
            Assert.assertEquals(productsPage.getPagetitle(), "Products");
        }
        else {
            Assert.assertTrue(loginPage.isErrorMsgDisplayed());
        }
//        productsPage = new ProductsPage(driver);
//        Assert.assertEquals(productsPage.getPagetitle(), properties.getProperty("PRODUCT_PAGE_TITLE"));
    }
}
