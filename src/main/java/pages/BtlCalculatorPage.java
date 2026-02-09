package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BtlCalculatorPage extends BtlBasePage {

    // --- אלמנטים צעד ראשון ---
    @FindBy(css = "h1")
    private WebElement calculatorHeader;

    @FindBy(xpath = "//label[contains(text(),'תלמיד ישיבה')]")
    private WebElement yeshivaStudentOption;

    @FindBy(xpath = "//label[contains(text(),'זכר')]")
    private WebElement maleOption;

    @FindBy(xpath = "//input[contains(@class, 'date')]")
    private WebElement birthDateField;

    @FindBy(xpath = "//input[contains(@id, 'StartNextButton')]")
    private WebElement startNextButton;

    // --- אלמנטים צעד שני ---
    @FindBy(xpath = "//h2[contains(text(),'צעד שני')]")
    private WebElement stepTwoHeader;

    @FindBy(xpath = "//input[contains(@id, 'rdb_GetNechut_1')]")
    private WebElement noDisabilityAllowanceInput;

    // איתור ה-Label שצמוד אליו (לפעמים האתר מגיב טוב יותר ללחיצה על ה-Label)
    @FindBy(xpath = "//label[contains(@for, 'rdb_GetNechut_1')]")
    private WebElement noDisabilityAllowanceLabel;

    @FindBy(xpath = "//input[contains(@id, 'StepNextButton') or @value='המשך']")
    private WebElement stepTwoNextButton;

    @FindBy(xpath = "//*[@id='totalAmount'] | //span[contains(@class, 'result')]")
    private WebElement totalResult;


    // איתור דמי ביטוח לאומי (43 ש"ח)
    @FindBy(xpath = "//li[contains(text(),'דמי ביטוח לאומי')]//strong")
    private WebElement nationalInsuranceAmount;

    // איתור דמי ביטוח בריאות (120.00 ש"ח)
    @FindBy(xpath = "//li[contains(text(),'דמי ביטוח בריאות')]//strong")
    private WebElement healthInsuranceAmount;

    // איתור סך הכל (163 ש"ח)
    @FindBy(xpath = "//li[contains(text(),'סך הכל')]//strong")
    private WebElement totalAmount;

    public BtlCalculatorPage(WebDriver driver) {
        super(driver);
    }

    // --- מתודות עזר (למניעת כפילויות) ---

    private void jsClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // --- מתודות הפעולה ---

    public String getHeaderText() {
        return wait.until(ExpectedConditions.visibilityOf(calculatorHeader)).getText();
    }

    public void fillStepOne(String birthDate) {
        // בחירות רדיו
        jsClick(yeshivaStudentOption);
        jsClick(maleOption);

        // מילוי תאריך
        wait.until(ExpectedConditions.visibilityOf(birthDateField));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = '" + birthDate + "';", birthDateField);
        js.executeScript("arguments[0].dispatchEvent(new Event('change'));", birthDateField);
        js.executeScript("arguments[0].dispatchEvent(new Event('blur'));", birthDateField);

        // לחיצה על המשך
        jsClick(startNextButton);
    }
    public void fillStepTwo() {
        // 1. המתנה שהשאלה תופיע
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[contains(@for, 'rdb_GetNechut_1')]")));

        // 2. לחיצה על ה-Label באמצעות ה-מתודה שיצרנו jsClick
        // אנחנו לוחצים על ה-Label כי הוא השטח הלחיץ הגדול יותר
        jsClick(noDisabilityAllowanceLabel);

        // 3. לחיצה על כפתור המשך של צעד שני
        jsClick(stepTwoNextButton);
    }

    public boolean isStepTwoVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(stepTwoHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public String getNationalInsurance() {
        return wait.until(ExpectedConditions.visibilityOf(nationalInsuranceAmount)).getText().trim();
    }

    public String getHealthInsurance() {
        return wait.until(ExpectedConditions.visibilityOf(healthInsuranceAmount)).getText().trim();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOf(totalAmount)).getText().trim();
    }
    public String getTotalInsurance() {
        // המתנה שהתוצאה תופיע ותכיל טקסט
        return wait.until(ExpectedConditions.visibilityOf(totalResult)).getText().trim();
    }
     }