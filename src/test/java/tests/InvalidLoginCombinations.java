package tests;

import base.BaseTestDD;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import utilities.DataProviders;

public class InvalidLoginCombinations extends BaseTestDD {
    LoginPage loginPage;

    @Test(dataProvider = "invalidLoginDataProvider", dataProviderClass = DataProviders.class)
    public void invalidLoginTestDD(String username, String pwd, String expError) throws InterruptedException {
        loginPage = new LoginPage(driver);
        loginPage.clearInputFields();
        loginPage.enterUsername(username);
        loginPage.enterPassword(pwd);
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isErrorMsgDisplayed());
        System.out.println(loginPage.getErrorMessage());
        Assert.assertEquals(loginPage.getErrorMessage(), expError);
        Thread.sleep(1000);
        loginPage.closeErrorMsg();
        Thread.sleep(1000);
    }

}
