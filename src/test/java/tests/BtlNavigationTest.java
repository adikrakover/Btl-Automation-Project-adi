package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.BtlBasePage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BtlNavigationTest extends BaseTest {

    @ParameterizedTest(name = "בדיקת ניווט לדף: {0}")
    @CsvSource({
             "מילואים,מילואים",
            "סיעוד, סיעוד",
             "ניידות,ניידות",
            "נכות כללית, נכות כללית",
            "שאירים,שאירים"
    })
    public void testBreadcrumbsNavigation(String subMenu, String expectedText) {
        BtlBasePage btlBase = new BtlBasePage(driver);

        // 1. ניווט עם ריחוף (השתמשנו ב-KITSBAOT שהגדרת ב-Enum)
        btlBase.navigateTo(BtlBasePage.MainMenu.KITSBAOT, subMenu);

        // 2. שליפת הטקסט מה-Breadcrumbs
        String actualBreadcrumbText = btlBase.getBreadcrumbsText().repeat(1);

        // הדפסה לצורך בקרה ב-Console
        System.out.println("דף: " + subMenu + " | Breadcrumb שנמצא: " + actualBreadcrumbText);

        // 3. אימות שהטקסט הנכון מופיע בנתיב הניווט
        assertTrue(actualBreadcrumbText.contains(expectedText),
                "הנתיב לא מכיל את המילה המצופה: " + expectedText);
    }
}