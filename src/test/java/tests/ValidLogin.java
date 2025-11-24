package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HeaderObjects;
import pageObjects.LoginPage;
import pageObjects.ProductsPage;


public class ValidLogin extends BaseTest {

//    private static final Logger log = LoggerFactory.getLogger(T01ValidLoginTest.class);
    LoginPage loginPage;
    ProductsPage productsPage;

    @Test(priority = 1)
    void verifyValidLogin() {
        loginPage = new LoginPage(driver);
        loginPage.enterUsername(properties.getProperty("username"));
        loginPage.enterPassword(properties.getProperty("password"));
        loginPage.clickLogin();
        productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPagetitle(), properties.getProperty("PRODUCT_PAGE_TITLE"));
        HeaderObjects header = new HeaderObjects(driver);
        header.openHamburgerMenu();
        header.clickLogoutBtn();
    }
}
