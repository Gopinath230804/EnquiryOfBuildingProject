package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.poi.ss.usermodel.Sheet;

import java.util.List;

public class IshaHomesPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    Sheet sheet;

    public IshaHomesPage(WebDriver driver, WebDriverWait wait,
                         JavascriptExecutor js, Sheet sheet) {
        this.driver = driver;
        this.wait = wait;
        this.js = js;
        this.sheet = sheet;
    }

    // NAVIGATION
    public void openSite(String url) {

        driver.get(url);
    }

    // POPUPS
    public void popUpChatbox() {
        try {
            WebElement chatCloseBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='livchat_close']")));
            js.executeScript("arguments[0].click();", chatCloseBtn);
        } catch (Exception e) {}
    }

    public void popUpChatItems() {
        try {
            WebElement CloseBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='indicator-close']/a")));
            js.executeScript("arguments[0].click();", CloseBtn);
        } catch (Exception e) {}
    }

    // COMPLETED PROJECT
    public void clickCompletedProject() {
        WebElement comProjectLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='menu-item-25810']/a")));
        comProjectLink.click();
    }

    public int getCompletedProjectsCount() {
        By items = By.xpath("//div[@id='boosted-tab-0']//h2[@class='item-title mb-2 ']/a");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(items));
        List<WebElement> projects = driver.findElements(items);
        System.out.println("Names of first five completed projects:");
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ". " + projects.get(i).getText());
        }
        return projects.size();
    }

    // CONTACT
    public void clickContactUs() {
        WebElement contactBtn = driver.findElement(By.xpath("//span[normalize-space()='Contact Us']"));
        js.executeScript("arguments[0].click();", contactBtn);
    }

    public boolean isContactBoxDisplayed() {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='main-wrap']/div/section[3]/div/div[1]/div/div[1]/div")));
        return box.isDisplayed();
    }

    public String getEmail() {
        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id='main-wrap']/div/section[3]/div/div[1]/div/div[1]/div/div/div/div/p[5]/a")));
        return email.getText();
    }
}