package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    //button[text()='Remove'] Remove Cart
    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[@data-test='title']")
    WebElement cartPageTitle;

    @FindBy(xpath = "//div[@data-test='cart-quantity-label']")
    WebElement qtyTitle;

    @FindBy(xpath = "//div[@data-test='cart-quantity-description']")
    WebElement descTitle;

    @FindBy(id = "continue-shopping") WebElement continueShoppingBtn;

    @FindBy(id = "checkout") WebElement checkoutBtn;

    @FindBy(id = "//button[text()='Remove'] Remove Cart") WebElement removeItemBtn;
}
