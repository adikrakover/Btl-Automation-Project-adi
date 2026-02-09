package tests;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BtlBasePage;
import pages.BtlInsurancePage;
import pages.BtlCalculatorPage;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BtlStudentTest extends BaseTest {
    @Test
    public void testYeshivaStudentCalculator() {
        BtlBasePage btlBase = new BtlBasePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        btlBase.navigateTo(BtlBasePage.MainMenu.DEMEI_BITUACH, "דמי ביטוח לאומי");

        BtlInsurancePage insurancePage = new BtlInsurancePage(driver);

        assertEquals("דמי ביטוח לאומי", insurancePage.getHeaderText());

          // 2. מעבר למחשבון

        insurancePage.clickToOpenCalculator();

        BtlCalculatorPage calcPage = new BtlCalculatorPage(driver);

        assertTrue(calcPage.getHeaderText().contains("תלמיד"), "כותרת המחשבון לא תקינה");

      // 3. צעד ראשון: תלמיד ישיבה ותאריך לידה (לפני 20 שנה)

        calcPage.fillStepOne("01/01/2004");

      // 4. צעד שני: בדיקה ומילוי

        assertTrue(calcPage.isStepTwoVisible(), "לא הגענו לצעד שני");

        calcPage.fillStepTwo();

        Assertions.assertEquals("48", calcPage.getNationalInsurance(), "דמי ביטוח לאומי לא תואמים");

        // בדיקת דמי ביטוח בריאות
        Assertions.assertEquals("123.00", calcPage.getHealthInsurance(), "דמי ביטוח בריאות לא תואמים");

        // בדיקת סך הכל
        Assertions.assertEquals("171", calcPage.getTotalAmount(), "סך הכל דמי ביטוח לא תואם");

        System.out.println("הבדיקה עברה! כל הנתונים בסיכום מדויקים.");
    }

     }


