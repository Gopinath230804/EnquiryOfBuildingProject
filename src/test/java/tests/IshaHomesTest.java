package tests;

import base.BaseTest;
import org.openqa.selenium.interactions.Actions;
import pages.IshaHomesPage;
import org.testng.annotations.*;

public class IshaHomesTest extends BaseTest {

    IshaHomesPage page;

    @Parameters("browser")
    @BeforeClass
    public void setUp(@Optional("Chrome") String browser) throws Exception {
        setUpExcel();
        try{
            setUpDriver(browser);
            updateExcelCell(sheet.getRow(1), 3, 4, "Browser launched successfully", "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(1), 3, 4, e.getMessage(), "Fail");
        }
        page = new IshaHomesPage(driver, wait, js, sheet);

    }

    @Test(priority = 1)
    public void openWebsite() {
        try{
            page.openSite("https://ishahomes.com");
            updateExcelCell(sheet.getRow(2), 3, 4, "Navigate to url successfully.", "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(2), 3, 4, "Not Navigate to url.", "Fail");
        }

        try{
            page.popUpChatbox();
            updateExcelCell(sheet.getRow(3), 3, 4, "PopUps handled successfully.", "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(3), 3, 4, e.getMessage(), "Fail");
        }
        page.popUpChatItems();
    }

    @Test(priority = 2)
    public void validateCompletedProjects() throws InterruptedException {
        try{
            page.clickCompletedProject();
            updateExcelCell(sheet.getRow(4), 3, 4, "Completed Project Link clicked successfully.", "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(4), 3, 4, e.getMessage(), "Fail");
        }
        page.popUpChatItems();
        int count = page.getCompletedProjectsCount();
        updateExcelCell(sheet.getRow(5), 3, 4, String.valueOf(count),
                count == 27 ? "Pass" : "Fail");

        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0, 5000)");
        Thread.sleep(1000);
    }

    @Test(priority = 3)
    public void validateContactSection() {
        try{
            page.clickContactUs();
            updateExcelCell(sheet.getRow(6), 3, 4, "Contuct Us Link clicked successfully.", "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(6), 3, 4, e.getMessage(), "Fail");
        }
        page.popUpChatItems();

        if (page.isContactBoxDisplayed()) {
            updateExcelCell(sheet.getRow(7), 3, 4, "Contuct Info Displayed successfully.", "Pass");
        }else {
            updateExcelCell(sheet.getRow(7), 3, 4, "Contuct Info Not Displayed.", "Fail");
        }

        try{
            String email = page.getEmail();
            System.out.println(email);
            updateExcelCell(sheet.getRow(8), 3, 4, email, "Pass");
        } catch (Exception e) {
            updateExcelCell(sheet.getRow(8), 3, 4, e.getMessage(), "Fail");
        }

    }

    @Test(priority = 4)
    public void takeScreenshotTest() {
        takeScreenshot(9);   // same Excel row you used
    }


    @AfterClass
    public void tearDown() throws Exception {
        driver.quit();
        updateExcelCell(sheet.getRow(10), 3, 4, "Browser Closed successfully.", "Pass");
        saveExcel();
    }
}