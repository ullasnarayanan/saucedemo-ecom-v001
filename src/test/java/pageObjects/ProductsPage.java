package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ProductsPage extends BasePage {

    public ProductsPage (WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[@class='title']")
    WebElement pageTitle;

    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<WebElement> inventoryItemContainer;

    @FindBy(xpath = "//a/div[@data-test='inventory-item-name']")
    List<WebElement> productNames;

    //Sort Options Locators
    @FindBy(xpath = "//select[@class='product_sort_container']")
    WebElement sortDropDown;

    @FindBy(xpath = "//select[@class='product_sort_container']/option")
    public List<WebElement> sortOptions;

    public String getPagetitle() {
        return pageTitle.getText();
    }

    public boolean isPageLoaded() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(pageTitle));
        try {
            return pageTitle.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public List<String> getSortOptionsList() {
        List<String> sortOptionsList = new ArrayList<String>();
        for(WebElement product: sortOptions){
            sortOptionsList.add(product.getText());
        }
        return sortOptionsList;
    }


    public void printProductNames() {
        for(WebElement prod: productNames) {
            System.out.println(prod.getText());
        }
    }

    public void clickProduct() {
        // Get the selected element
        int randomIndex = ThreadLocalRandom.current().nextInt(0, productNames.size());
        System.out.println("Index Generate: " + randomIndex);
        WebElement randomProduct = productNames.get(randomIndex);
        randomProduct.click();
    }

    public void clickSortDropdown() {
        sortDropDown.click();
    }

    public void selectDropdownOption(String option) {
        sortDropDown.click();
        Select sortingDropdown = new Select(sortDropDown);
        sortingDropdown.selectByVisibleText(option);
    }

    public void clickAddToCartByProductName(String productName) {
        for (WebElement item : inventoryItemContainer) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equalsIgnoreCase(productName)) {
                item.findElement(By.xpath(".//button[text()='Add to cart']")).click();
                return;
            }
        }
    }

    public boolean isProductListedInCart(String productName) {
        for(WebElement item: inventoryItemContainer) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if(name.equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public void clickRemoveFromCartByProductName(String productName) {
        for (WebElement item : inventoryItemContainer) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equalsIgnoreCase(productName)) {
                item.findElement(By.xpath(".//button[text()='Remove']")).click();
                return;
            }
        }
    }

    public boolean checkIfProductInCart(String productName) {
        for (WebElement item : inventoryItemContainer) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equalsIgnoreCase(productName)) {
                return (item.findElement(By.xpath(".//button[text()='Remove']")).isDisplayed());
            }
        }
        return false;
    }
}
