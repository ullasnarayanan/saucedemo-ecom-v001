package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    //Data Provider for Login Test
    @DataProvider(name = "loginDataProvider")
    public Object[][] getUserLoginData() throws IOException {
        String filePath = "./testdata/userlist.xlsx";
        String sheetName = "sheet_users";
        ExcelFileUtility excelUtility = new ExcelFileUtility(filePath);
        int totalRows = excelUtility.getRowCount(sheetName);
        int totalColumns = excelUtility.getColumncount(sheetName, 1);
        Object[][] loginData = new Object[totalRows][totalColumns];

        //Read each cell data from the file and assign it to loginData object.
        for (int i = 1; i <= totalRows; i++) {
            String username = excelUtility.getCellData(sheetName, i, 0);
            String pwd = excelUtility.getCellData(sheetName, i, 1);
            String isValidStr = excelUtility.getCellData(sheetName, i, 2);

            loginData[i - 1][0] = username;
            loginData[i - 1][1] = pwd;
            loginData[i - 1][2] = Boolean.parseBoolean(isValidStr.trim());
        }
        return loginData;
    }

    //DataProvider for Invalid Login Combinations
    @DataProvider(name = "invalidLoginDataProvider")
    public Object[][] getInvalidLoginData() throws IOException {
        String filePath = "./testdata/userlist.xlsx";
        String sheetName = "invalid_credentrials_combo";
        ExcelFileUtility excelUtility = new ExcelFileUtility(filePath);
        int totalRows = excelUtility.getRowCount(sheetName);
        int totalColumns = excelUtility.getColumncount(sheetName, 1);
        Object[][] invalidLoginData = new Object[totalRows][totalColumns];

        //Read each cell data from the file and assign it to loginData object.
        for (int i = 1; i <= totalRows; i++) {
            String username = excelUtility.getCellData(sheetName, i, 0);
            String pwd = excelUtility.getCellData(sheetName, i, 1);
            String expErrorMsg = excelUtility.getCellData(sheetName, i, 2);

            invalidLoginData[i - 1][0] = username;
            invalidLoginData[i - 1][1] = pwd;
            invalidLoginData[i - 1][2] = expErrorMsg;
        }
        return invalidLoginData;
    }

    //DataProvider3

    //DataProvider4

}
