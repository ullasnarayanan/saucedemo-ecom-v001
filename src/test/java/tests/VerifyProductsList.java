package tests;

import base.AuthenticatedTest;
import org.testng.annotations.Test;
import pageObjects.ProductsPage;

public class VerifyProductsList extends AuthenticatedTest {
    ProductsPage productsPage;

    @Test
    public void verifyProductsinList() {
        productsPage =  new ProductsPage(driver);
        System.out.println("List of Products available: ");
        productsPage.printProductNames();
    }
}
