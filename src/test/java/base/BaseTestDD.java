package base;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;
import pageObjects.HeaderObjects;
import pageObjects.LoginPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BaseTestDD {

    ChromeOptions chromeOptions;
    protected SoftAssert softAssert;
    protected WebDriver driver;
    protected WebDriverWait myWait;
    public Properties properties;
    protected FileInputStream file;

    @BeforeMethod()
    public void setup() throws IOException {
        loadProperties();
        initializeDriver();
        launchApp();
    }

    @AfterMethod
    public void teardown() throws InterruptedException, IOException {
        Thread.sleep(3000);
        driver.quit();
        file.close();
    }

    protected void initializeDriver() {
        chromeOptions = new ChromeOptions();
        setupChromeOptions();
        driver = new ChromeDriver(chromeOptions);
        softAssert = new SoftAssert();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//        myWait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        driver.manage().window().maximize();

    }

    protected void launchApp() {
        driver.get(properties.getProperty("appURL"));
    }

    public void loadProperties() throws IOException {
        try {
            file = new FileInputStream(".//src//test//resources//config.properties");
            properties = new Properties();
            properties.load(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setupChromeOptions() {
        Map<String, Object> chromePrefs = new HashMap<String, Object>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        chromePrefs.put("profile.password_manager_leak_detection", false);
        chromeOptions.setExperimentalOption("prefs", chromePrefs);
        chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        chromeOptions.addArguments("--start-maximized");
    }

    // ===== Utility methods =====
    public void doLogin(String username, String pwd) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(pwd);
        loginPage.clickLogin();
    }

    public void doLogout() {
        HeaderObjects header = new HeaderObjects(driver);
        header.openHamburgerMenu();
        header.clickLogoutBtn
                ();
    }

    public static String getTimeStamp() {
        LocalDateTime now = LocalDateTime.now();
        // Define format -> adjust as needed
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss");
        return now.format(formatter);
    }

    public String captureScreenshot(String testname) throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir") + "/screenshots/" + testname + "_" + getTimeStamp() + ".png";
        FileUtils.copyFile(srcFile, new File(targetFilePath));
        return targetFilePath;
    }

}

    /*

    @BeforeMethod
    public void testMethodSetup(Method method) {
        if (method.getName().equals("verifyValidLogin")) {
                return; // Skip setup
            }
        doLogin();

    @AfterMethod
    public void testMethodClose(Method method) {
        HeaderObjects header = new HeaderObjects(driver);
        header.openHamburgerMenu();
        header.clickLogoutMenuOption();
    }

    */


