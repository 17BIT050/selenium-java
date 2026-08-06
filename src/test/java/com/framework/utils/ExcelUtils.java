package com.framework.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;

public class ExcelUtils {

    public static Object[][] getTestData(String sheetName) {
        try {
            InputStream file = ExcelUtils.class.getClassLoader().getResourceAsStream("TestData.xlsx");
            if (file == null) {
                // Fallback mock test data if Excel file is absent
                return new Object[][]{
                        {"tomsmith", "SuperSecretPassword!", true},
                        {"invalidUser", "wrongPassword", false}
                };
            }
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rowCount][colCount];
            for (int i = 0; i < rowCount; i++) {
                Row row = sheet.getRow(i + 1);
                for (int j = 0; j < colCount; j++) {
                    DataFormatter formatter = new DataFormatter();
                    data[i][j] = formatter.formatCellValue(row.getCell(j));
                }
            }
            workbook.close();
            return data;
        } catch (Exception e) {
            // Fallback default dataset
            return new Object[][]{
                    {"tomsmith", "SuperSecretPassword!", true},
                    {"invalidUser", "wrongPassword", false}
            };
        }
    }
}