package base;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;


import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class BaseTest {

    public WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;
    protected Workbook wb;
    protected Sheet sheet;
    protected String excelPath;

    public void setUpExcel() throws Exception {
        excelPath = System.getProperty("user.dir") + "\\ExcelFile\\IshaHomesExcel.xlsx";
        FileInputStream fis = new FileInputStream(excelPath);
        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheetAt(0);
        fis.close();
    }

    public void saveExcel() throws Exception {
        FileOutputStream fos = new FileOutputStream(excelPath);
        wb.write(fos);
        fos.close();
        wb.close();
    }

    public void setUpDriver(String dName) {
        if (dName.equalsIgnoreCase("Chrome")) {
            driver = new org.openqa.selenium.chrome.ChromeDriver();
        } else if (dName.equalsIgnoreCase("Edge")) {
            driver = new org.openqa.selenium.edge.EdgeDriver();
        } else if (dName.equalsIgnoreCase("Firefox")) {
            driver = new org.openqa.selenium.firefox.FirefoxDriver();
        } else {
            throw new RuntimeException("Wrong browser name");
        }

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        js = (JavascriptExecutor) driver;
        driver.manage().window().maximize();
    }

    public void updateExcelCell(Row row, int actualCol, int statusCol,
                                String actualValue, String statusValue) {

        Cell actual = row.getCell(actualCol);
        if (actual == null) actual = row.createCell(actualCol);
        actual.setCellValue(actualValue);

        Cell status = row.getCell(statusCol);
        if (status == null) status = row.createCell(statusCol);
        status.setCellValue(statusValue);
    }


    public void takeScreenshot(int excelRow) {

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File sourceFile = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));

            File targetFile = new File(
                    System.getProperty("user.dir") +
                            "\\Screenshots\\fullpage" + timestamp + ".png"
            );

            sourceFile.renameTo(targetFile);

            System.out.println("Successfully taken Screenshot");
            updateExcelCell(sheet.getRow(excelRow), 3, 4,
                    "Capture Screenshot successfully.", "Pass");

        } catch (Exception e) {
            System.out.println("Fail to take Screenshot");
            updateExcelCell(sheet.getRow(excelRow), 3, 4,
                    e.getMessage(), "Fail");
        }
    }

}