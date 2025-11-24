package samplerun;

import org.testng.annotations.Test;
import utilities.DataProviders;

public class SampleRun {
    @Test(priority = 1, dataProvider = "invalidLoginDataProvider",dataProviderClass = DataProviders.class)
    public void loginTestData(String username, String pwd, String err) {
        System.out.println(username + " - " + pwd + " - " + err);
    }
}
