package tests;

import base.AuthenticatedTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.ProductsPage;

import java.util.Arrays;
import java.util.List;

public class SortingOptions extends AuthenticatedTest {

    ProductsPage productsPage;

    @Test(priority = 1)
    public void verifySortOptionsList() {
        productsPage = new ProductsPage(driver);
        List<String> expectedSortOptions = Arrays.asList("Name (A to Z)","Name (Z to A)","Price (low to high)","Price (high to low)");
        List<String> actualSortOptions = productsPage.getSortOptionsList();
        Assert.assertEquals(actualSortOptions,expectedSortOptions);
    }

    @Test(priority = 2)
    public void sortByNameDesc() {
//        doLogin();
        productsPage.clickSortDropdown();
        productsPage.selectDropdownOption("Name (Z to A)");
    }

    @Test(priority = 3)
    public void sortByPriceLowtoHigh() {
        productsPage.selectDropdownOption("Price (low to high)");
    }

    @Test(priority = 4)
    public void sortByPriceHightoLow() {
        productsPage.selectDropdownOption("Price (high to low)");
    }

    @Test(priority = 5)
    public void sortByNameAsc() {
        productsPage.selectDropdownOption("Name (A to Z)");
    }
}
