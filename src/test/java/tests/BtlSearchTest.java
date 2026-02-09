package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BtlHomePage;
import java.time.Duration;

public class BtlSearchTest extends BaseTest {

    private BtlHomePage homePage;

    @Test
    public void testSearchFunctionality() {
        // איתחול ה-Page Object (הדרייבר מגיע מה-BaseTest)
        homePage = new BtlHomePage(driver);

        String searchTerm = "חישוב סכום דמי לידה ליום";

        // ביצוע החיפוש
        homePage.searchSite(searchTerm);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // שימוש ב-XPath גמיש לווידוא תוצאות
        String xpathExpression = "//*[contains(text(), '" + searchTerm + "')]";

        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpathExpression)));
            System.out.println("הטקסט נמצא בהצלחה בתוצאות החיפוש!");
        } catch (Exception e) {
            Assertions.fail("הטסט נכשל: הטקסט '" + searchTerm + "' לא נמצא בדף התוצאות.");
        }
    }
}