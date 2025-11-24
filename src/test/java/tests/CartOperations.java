package tests;

import base.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.ProductsPage;

public class CartOperations extends AuthenticatedTest {
    ProductsPage productsPage;
    String item;
    @Test
    public void addItemToCartTest() {
       item = properties.getProperty("CART_TEST_ITEM");
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.clickAddToCartByProductName(item);
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Assert.assertTrue(productsPage.isProductListedInCart(item));
        productsPage.clickRemoveFromCartByProductName(item);
    }

    @Test
    public void removeCartItemFromListingPage() {
        item = properties.getProperty("CART_TEST_ITEM");
        productsPage = new ProductsPage(driver);
        productsPage.clickAddToCartByProductName(item);
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        if(productsPage.checkIfProductInCart(item)) {
            productsPage.clickRemoveFromCartByProductName(item);
        }

    }
}
