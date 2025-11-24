package tests;

import base.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductsPage;


public class VerifyProductDetailsPage extends AuthenticatedTest {
    ProductsPage productsPage;
    ProductDetailsPage prodDetails;

    @Test
    public void verifyProductDetails() {
        productsPage = new ProductsPage(driver);
        productsPage.clickProduct();
        prodDetails = new ProductDetailsPage(driver);
        Assert.assertTrue(prodDetails.isProductImageDisplayed());
        Assert.assertTrue(prodDetails.isProductDescriptionDisplayed());
        Assert.assertTrue(prodDetails.isProductNameDisplayed());
        Assert.assertTrue(prodDetails.isProducPriceDisplayed());
        Assert.assertTrue(prodDetails.isAddtoCartBtnDisplayed());
    }

    @Test
    public void backNavigationFromProductDetailsPage() {
        productsPage = new ProductsPage(driver);
        productsPage.clickProduct();
        prodDetails = new ProductDetailsPage(driver);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        prodDetails.clickBacktoProducts();
        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(actualURL, expectedURL);
        Assert.assertEquals(productsPage.getPagetitle(), "Products");
    }
}



