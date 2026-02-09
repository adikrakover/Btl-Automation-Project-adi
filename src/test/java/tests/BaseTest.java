package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions; // ייבוא חדש
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        // 1. הגדרת אפשרויות דפדפן
        ChromeOptions options = new ChromeOptions();

        // ביטול חסימת פופ-אפים - זה התיקון הקריטי למחשבון ביטוח לאומי!
        options.addArguments("--disable-popup-blocking");

        // הגדרה שתעזור במניעת שגיאות CDP שראינו בלוגים
        options.addArguments("--remote-allow-origins=*");

        // 2. אתחול הדרייבר עם האופציות
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // כניסה לאתר
        driver.get("https://www.btl.gov.il/");
    }
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            // סגירת הדפדפן בסיום כל טסט
            driver.quit();
        }
    }
}