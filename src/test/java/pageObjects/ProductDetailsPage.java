package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage{
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "back-to-products")    WebElement backToProductsBtn;

    @FindBy(xpath = "//img[@class='inventory_details_img']") WebElement productImage;

    @FindBy(xpath = "//div[@data-test='inventory-item-name']") WebElement productName;

    @FindBy(xpath = "//div[@data-test='inventory-item-desc']") WebElement productDesc;

    @FindBy(xpath = "//div[@data-test='inventory-item-price']") WebElement productPrice;

    @FindBy(id= "add-to-cart") WebElement addToCartBtn;

    public boolean isProductImageDisplayed() {
        return productImage.isDisplayed();
    }

    public boolean isProductNameDisplayed() {
        return productName.isDisplayed();
    }

    public boolean isProductDescriptionDisplayed() {
        return productDesc.isDisplayed();
    }

    public boolean isProducPriceDisplayed() {
        return productPrice.isDisplayed();
    }

    public boolean isAddtoCartBtnDisplayed() {
        return addToCartBtn.isDisplayed();
    }

    public boolean isBackBtnDisplayed() {
        return backToProductsBtn.isDisplayed();
    }

    public void clickBacktoProducts() {
        backToProductsBtn.click();
    }

}
