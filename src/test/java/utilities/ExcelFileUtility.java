package utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelFileUtility {
    public static FileInputStream fileIn;
    public static FileOutputStream fileOut;
    public static XSSFWorkbook workbook;
    public static XSSFSheet worksheet;
    public static XSSFRow row;
    public static XSSFCell cell;
    public static XSSFCellStyle cellStyle;
    String filePath;

    public ExcelFileUtility(String path) {
        this.filePath = path;
    }

    public int getRowCount(String sheetName) throws IOException {
        fileIn = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fileIn);
        worksheet = workbook.getSheet(sheetName);
        int rowCount = worksheet.getLastRowNum();
        workbook.close();
        fileIn.close();
        return rowCount;
    }

    public int getColumncount(String sheetName, int rowNum) throws IOException {
        fileIn = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fileIn);
        worksheet = workbook.getSheet(sheetName);
        row = worksheet.getRow(rowNum);
        int columnCount = row.getLastCellNum();
        workbook.close();
        fileIn.close();
        return columnCount;
    }

    public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
        fileIn = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fileIn);
        worksheet = workbook.getSheet(sheetName);
        row = worksheet.getRow(rowNum);
        cell = row.getCell(colNum);
        String data;
        try {
            DataFormatter formatter = new DataFormatter();
            data = formatter.formatCellValue(cell);
        } catch (Exception e) {
            data = "";
        }
        workbook.close();
        fileIn.close();
        return data;
    }

    public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {
        fileIn = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fileIn);
        worksheet = workbook.getSheet(sheetName);
        row = worksheet.getRow(rowNum);
        if (row == null) {
            row = worksheet.createRow(rowNum);
        }
        cell = row.createCell(colNum);
        cell.setCellValue(data);
        fileOut = new FileOutputStream(filePath);
        workbook.write(fileOut);
        workbook.close();
        fileOut.close();
        fileIn.close();
    }

}
