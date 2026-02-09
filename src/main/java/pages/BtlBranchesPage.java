package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BtlBranchesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "h1")
    private WebElement mainHeader;

    // לוקייטור לסניף הראשון ברשימה - מחפש קישור בתוך רשימת הסניפים
    @FindBy(xpath = "(//a[contains(@class, 'btl-branch-name')])[1] | (//a[contains(@href, 'Snif')])[1]")
    private WebElement firstBranch;

    // לוקייטורים גמישים שמחפשים את כותרות המידע בתוך כרטיס הסניף שנפתח
    @FindBy(xpath = "//*[contains(text(),'כתובת')]")
    private WebElement addressField;

    @FindBy(xpath = "//*[contains(text(),'קבלת קהל')]")
    private WebElement receptionField;

    @FindBy(xpath = "//*[contains(text(),'מענה טלפוני')]")
    private WebElement phoneServiceField;

    public BtlBranchesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public String getHeaderText() {
        wait.until(ExpectedConditions.visibilityOf(mainHeader));
        return mainHeader.getText();
    }

    public void selectFirstBranch() {
        // מחכה שהסניף יהיה לחיץ ואז גולל אליו ולוחץ
        wait.until(ExpectedConditions.elementToBeClickable(firstBranch));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstBranch);

        // לחיצה באמצעות JS ליתר ביטחון אם יש שכבות שמסתירות
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstBranch);
    }

    public boolean isBranchInfoDisplayed() {
        // המתנה ארוכה יותר לטעינת הנתונים הדינמיים של הסניף
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            System.out.println("בודק הופעת פרטי סניף...");

            longWait.until(ExpectedConditions.visibilityOf(addressField));
            System.out.println("V - נמצא שדה כתובת");

            longWait.until(ExpectedConditions.visibilityOf(receptionField));
            System.out.println("V - נמצא שדה קבלת קהל");

            longWait.until(ExpectedConditions.visibilityOf(phoneServiceField));
            System.out.println("V - נמצא שדה מענה טלפוני");

            return true;
        } catch (Exception e) {
            System.out.println("X - לא נמצא אחד השדות. שגיאה: " + e.getMessage());
            return false;
        }
    }
}