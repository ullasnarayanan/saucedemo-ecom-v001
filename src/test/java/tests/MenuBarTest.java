package tests;

import base.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HeaderObjects;

public class MenuBarTest extends AuthenticatedTest {

    HeaderObjects header;

    @Test
    public void verifyMenuOpenFunction() throws InterruptedException {
        header = new HeaderObjects(driver);
        header.openHamburgerMenu();
        Assert.assertTrue(header.isAllItemsDisplayed(), "All Items option missing in Menu");
        Assert.assertTrue(header.isAboutDisplayed(), "About option missing in Menu");
        Assert.assertTrue(header.isLogoutDisplayed(), "Logout option missing in Menu");
        Assert.assertTrue(header.isResetStateDisplayed(), "Reset App State option missing in Menu");
        header.closeHamburgerMenu();
    }

    @Test
    public void verifyMenuOptionsText() throws InterruptedException {
        header = new HeaderObjects(driver);
        header.openHamburgerMenu();
        Assert.assertTrue(header.doMenuTextsMatch());
        header.printMenuOptions();
        header.closeHamburgerMenu();
    }

}
