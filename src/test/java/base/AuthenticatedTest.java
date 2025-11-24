package base;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class AuthenticatedTest extends BaseTest{

    @BeforeClass
    public void loginBeforeClass() throws IOException {
        doLogin(properties.getProperty("username"), properties.getProperty("password"));
    }

    @AfterClass
    public void logoutAfterClass() throws IOException, InterruptedException {
        Thread.sleep(1500);
        doLogout();
        super.teardown();
    }
}
