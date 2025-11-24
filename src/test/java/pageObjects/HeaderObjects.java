package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HeaderObjects extends BasePage {

    public HeaderObjects(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "react-burger-menu-btn")   WebElement openMenuBtn;
    @FindBy(id="react-burger-cross-btn") WebElement closeMenuBtn;
    @FindBy(css = ".bm-item-list") WebElement sideMenuContainer;
    @FindBy(xpath = "//*[@class='bm-item-list']/a[normalize-space()='All Items']")   WebElement allItemsMenuBtn;
    @FindBy(xpath = "//*[@class='bm-item-list']/a[normalize-space()='About']")  WebElement aboutMenuBtn;
    @FindBy(xpath = "//*[@class='bm-item-list']/a[normalize-space()='Logout']") WebElement logoutMenuBtn;
    @FindBy(xpath = "//*[@class='bm-item-list']/a[normalize-space()='Reset App State']")    WebElement resetStateMenuBtn;

    public void openHamburgerMenu() {
        openMenuBtn.click();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(sideMenuContainer));
    }

    public void closeHamburgerMenu() {
        closeMenuBtn.click();
    }

    public void clickAllItemsMenuOption() {
        allItemsMenuBtn.click();
    }

    public void clickAboutMenuOption() {
        aboutMenuBtn.click();
    }

    public void clickLogoutBtn() {
        logoutMenuBtn.click();
    }

    //Methods to see if menu items are displayed
    public boolean isAllItemsDisplayed() { return allItemsMenuBtn.isDisplayed(); }

    public boolean isAboutDisplayed() { return aboutMenuBtn.isDisplayed(); }

    public boolean isLogoutDisplayed() { return logoutMenuBtn.isDisplayed(); }

    public boolean isResetStateDisplayed() { return resetStateMenuBtn.isDisplayed(); }

    //Verify text of menu options
    public boolean doMenuTextsMatch() {
        ArrayList<String> expMenuOptions = new ArrayList<>(Arrays.asList("All Items", "About", "Logout", "Reset App State"));
        List<String> actualMenuOptions = Arrays.asList(
                allItemsMenuBtn.getText().trim(),
                aboutMenuBtn.getText().trim(),
                logoutMenuBtn.getText().trim(),
                resetStateMenuBtn.getText().trim()
        );
        return actualMenuOptions.equals(expMenuOptions);
    }

    public void printMenuOptions() {
        ArrayList<String> expMenuOptions = new ArrayList<>(Arrays.asList("All Items", "About", "Logout", "Reset App State"));
        List<String> actualMenuOptions = Arrays.asList(
                allItemsMenuBtn.getText().trim(),
                aboutMenuBtn.getText().trim(),
                logoutMenuBtn.getText().trim(),
                resetStateMenuBtn.getText().trim()
        );
        System.out.println("Actual Menu: " + actualMenuOptions);
        System.out.println("Expected Menu: "+ expMenuOptions);
    }

}
