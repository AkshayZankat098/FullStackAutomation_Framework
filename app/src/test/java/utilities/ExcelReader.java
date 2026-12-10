package utilities;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    private static final String RESOURCE_PATH =
            "TestData/Pre-Order Meals APIs Test Cases.xlsx";
    private static final String SHEET_NAME = "Test Cases GET";

    public static Object[][] getTestData() {

        try (InputStream input = openExcelResource()) {
            if (input == null) {
                throw new IllegalArgumentException("Excel resource not found: " + RESOURCE_PATH);
            }

            try (Workbook wb = new XSSFWorkbook(input)) {

                Sheet sheet = wb.getSheet(SHEET_NAME);
                if (sheet == null) {
                    throw new IllegalArgumentException("Excel sheet not found: " + SHEET_NAME);
                }

                DataFormatter formatter = new DataFormatter();
                Row header = sheet.getRow(0);
                int columns = header.getLastCellNum();

                List<Object[]> data = new ArrayList<>();

                for (int r = 1; r <= sheet.getLastRowNum(); r++) {

                    Row row = sheet.getRow(r);
                    if (row == null || formatter.formatCellValue(row.getCell(0)).trim().isEmpty()) {
                        continue;
                    }

                    Map<String, String> map = new LinkedHashMap<>();

                    for (int c = 0; c < columns; c++) {

                        String key = formatter.formatCellValue(header.getCell(c)).trim();

                        if (!key.isEmpty()) {
                            String value = row.getCell(c) == null
                                    ? ""
                                    : formatter.formatCellValue(row.getCell(c)).replace(",", "").trim();

                            map.put(key, value);
                            map.put(normalizeKey(key), value);
                        }
                    }

                    data.add(new Object[]{map});
                }

                return data.toArray(new Object[0][]);
            }

        } catch (Exception e) {
            throw new RuntimeException("Unable to read Excel resource: " + RESOURCE_PATH, e);
        }
    }

    private static InputStream openExcelResource() throws Exception {
        InputStream resource = ExcelReader.class.getClassLoader().getResourceAsStream(RESOURCE_PATH);
        if (resource != null) {
            return resource;
        }

        java.io.File sourceFile = new java.io.File("app/src/test/resources/" + RESOURCE_PATH);
        return sourceFile.isFile() ? new FileInputStream(sourceFile) : null;
    }

    private static String normalizeKey(String key) {
        return key == null ? "" : key.toLowerCase().replaceAll("[^a-z0-9]", "");
    }
}