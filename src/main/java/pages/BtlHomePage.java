package pages;

import org.openqa.selenium.WebDriver;

/**
 * מחלקה המייצגת את דף הבית של אתר ביטוח לאומי.
 * יורשת מ-BtlBasePage כדי לקבל את כל פונקציות התפריט והחיפוש.
 */
public class BtlHomePage extends BtlBasePage {

    /**
     * בנאי לדף הבית
     * @param driver - הדרייבר שמועבר מהטסט
     */
    public BtlHomePage(WebDriver driver) {
        // קריאה לבנאי של BtlBasePage, שבתורו קורא ל-BasePage
        // זה מבטיח שכל האלמנטים בכל רמות ההיררכיה יאותחלו
        super(driver);
    }
}