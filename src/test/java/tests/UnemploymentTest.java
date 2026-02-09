package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BtlBasePage;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UnemploymentTest extends BaseTest {

    @Test
    public void testUnemploymentCalculator() {
        BtlBasePage btlBase = new BtlBasePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        btlBase.navigateTo(BtlBasePage.MainMenu.KITSBAOT, "אבטלה");

        driver.findElement(By.partialLinkText("מחשבוני דמי אבטלה")).click();
        driver.findElement(By.partialLinkText("חישוב דמי אבטלה")).click();

        // 3. מילוי תאריך הפסקת עבודה (משתמש בסיומת של ה-ID שרואים בצילום)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[id$='PiturimDate_Date']")));
        WebElement dateField = driver.findElement(By.cssSelector("input[id$='PiturimDate_Date']"));
        dateField.clear();
        dateField.sendKeys("01/01/2026");


        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id$='rdb_age_1']")));
        WebElement ageRadioOver28 = driver.findElement(By.cssSelector("input[id$='rdb_age_1']"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ageRadioOver28);

        // לחיצה על כפתור המשך (לפי הסיומת StartNextButton שרואים ב-Inspect)
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[id$='StartNextButton']")));
        WebElement nextBtn = driver.findElement(By.cssSelector("input[id$='StartNextButton']"));

        // לחיצה בטוחה באמצעות JavaScript למניעת חסימות
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextBtn);

        // 1. המתנה לטעינת דף השכר (נחכה לשדה השכר הראשון)
        // 1. המתנה לטעינת שדה השכר הראשון בטבלה
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[id$='_Txt_Sallary']")));

// 2. מילוי סכומי השתכרות עבור 6 חודשים
// שימי לב: ה-ID באתר משתמש בפורמט ctl02, ctl03 וכו' עבור כל שורה
        for (int i = 2; i <= 7; i++) {
            // בניית הסלקטור לפי המבנה שראינו ב-Inspect: ctl02_Txt_Sallary
            String rowId = String.format("ctl%02d_Txt_Sallary", i);
            WebElement salaryField = driver.findElement(By.cssSelector("input[id$='" + rowId + "']"));

            salaryField.clear();
            salaryField.sendKeys("8000");
        }

       // 1. הגדרת כפתור ההמשך של שלב מילוי השכר (שימי לב לסיומת StepNextButton)
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[id$='StepNextButton']")));
        WebElement nextStepBtn = driver.findElement(By.cssSelector("input[id$='StepNextButton']"));

       // 2. גלילה אל הכפתור כדי לוודא שהוא גלוי על המסך
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextStepBtn);
        // 3. לחיצה באמצעות JavaScript כדי לעקוף כל חסימה
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextStepBtn);

        // 1. המתנה להופעת דף התוצאות (נחפש אלמנט שייחודי לסוף התהליך)
        // 1. המתנה עד שהטקסט "תוצאות החישוב" יופיע על המסך
       // זה מוודא שהדף סיים להיטען ושהחישוב בוצע [cite: 7, 56]
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "תוצאות החישוב"));

// 2. בדיקה ששלושת הנתונים הנדרשים מופיעים בדף [cite: 57]
// אנחנו בודקים את הטקסט ישירות כפי שמופיע בצילום המסך שלך
        boolean isAvgWageVisible = driver.getPageSource().contains("שכר יומי ממוצע לצורך חישוב דמי אבטלה"); //
        boolean isDailyBenefitVisible = driver.getPageSource().contains("דמי אבטלה ליום"); // [cite: 59]
        boolean isMonthlyBenefitVisible = driver.getPageSource().contains("דמי אבטלה לחודש"); // [cite: 60]

// 3. אימות סופי (Assertions)
        assertTrue(isAvgWageVisible, "הנתון 'שכר יומי ממוצע' לא נמצא בדף התוצאות");
        assertTrue(isDailyBenefitVisible, "הנתון 'דמי אבטלה ליום' לא נמצא בדף התוצאות");
        assertTrue(isMonthlyBenefitVisible, "הנתון 'דמי אבטלה לחודש' לא נמצא בדף התוצאות");

        System.out.println("הבדיקה עברה בהצלחה! כל הנתונים מופיעים בדף.");
}
     }