package pageObjects;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage (WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#user-name")  WebElement usernameField;

    @FindBy(css = "#password") WebElement passwordField;

    @FindBy(xpath = "//input[@id='login-button']" ) WebElement loginBtn;

    @FindBy(xpath = "//*[@class='error-message-container error']//h3[@data-test='error']") WebElement loginErrorMsg;

    @FindBy(xpath = "//button[@data-test='error-button']") WebElement errorCloseBtn;

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String pwd) {
        passwordField.sendKeys(pwd);
    }

    public void clickLogin() {loginBtn.click();}

    public boolean isErrorMsgDisplayed() {
        try {
            return loginErrorMsg.isDisplayed(); // your locator
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return loginErrorMsg.getText();
    }

    public void closeErrorMsg() {
        errorCloseBtn.click();
    }
    public void clearInputFields() {
        usernameField.clear();
        passwordField.clear();
    }

}
