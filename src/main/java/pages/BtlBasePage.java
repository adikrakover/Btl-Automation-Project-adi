package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class BtlBasePage extends BasePage {

    // --- 1. הגדרת ENUM לתפריט הראשי ---
    public enum MainMenu {
        DEMEI_BITUACH("דמי ביטוח"),
        SNIFIM("סניפים וערוצי שירות"),
        ABOUT("אודות"),
        FORMS("טפסים ואישורים"),
        RIGHTS("זכויות וקצבאות"),
        KITSBAOT("קצבאות והטבות");

        private String menuText;
        MainMenu(String menuText) { this.menuText = menuText; }
        public String getMenuText() { return menuText; }
    }

    // --- 2. הגדרת אלמנטים (Locators) ---

    @FindBy(id = "TopQuestions")
    private WebElement searchField;

    @FindBy(partialLinkText = "מחשבון לחישוב דמי הביטוח")
    private WebElement calculatorLink;

    @FindBy(linkText = "סניפים וערוצי שירות")
    private WebElement branchesButton;

    // --- 3. בנאי (Constructor) ---
    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    // --- 4. פונקציות ביצוע (Methods) ---

    /**
     * פונקציית ניתוב מושלמת: מבצעת ריחוף מעל התפריט הראשי ואז לחיצה על תת-תפריט
     */
    public void navigateTo(MainMenu menu, String subMenuText) {
        // 1. מציאת התפריט הראשי (למשל 'דמי ביטוח') ולחיצה עליו כדי לפתוח
        WebElement mainTab = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'" + menu.getMenuText() + "')]")));
        mainTab.click();

        // 2. מציאת תת-התפריט (למשל 'דמי ביטוח לאומי')
        // השתמשתי ב-presenceOfElementLocated כי הוא מוצא אותו ב-HTML גם אם הוא עדיין לא "נראה"
        WebElement subMenu = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(text(),'" + subMenuText + "')]")));

        // 3. לחיצה באמצעות JavaScript (עוקף בעיות ריחוף/נראות)
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", subMenu);
    }

    /**
     * החזרת אלמנט ה-Breadcrumbs בצורה חסינה
     */
    public String getBreadcrumbsText() {
        try {
            // ממתין לאלמנט שמכיל את המילה 'דף הבית' בתוך נתיב הניווט
            WebElement breadcrumbArea = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(@class, 'breadcrumb') or contains(@class, 'path') or @aria-label='נתיב ניווט']")));

            return breadcrumbArea.getText().trim();
        } catch (Exception e) {
            // אם הוא לא מצא לפי קלאס, ננסה לשלוף כל טקסט שנמצא מעל הכותרת הראשית (H1)
            return (String) ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return document.querySelector('.breadcrumb-list, .path, #breadcrumbs')?.innerText || 'לא נמצא נתיב'");
        }
    }

    public void searchSite(String searchTerm) {
        wait.until(ExpectedConditions.visibilityOf(searchField));
        searchField.clear();
        searchField.sendKeys(searchTerm + Keys.ENTER);
    }

    public void clickToOpenCalculator() {
        wait.until(ExpectedConditions.elementToBeClickable(calculatorLink)).click();
    }

    public BtlBranchesPage clickOnBranches() {
        wait.until(ExpectedConditions.elementToBeClickable(branchesButton)).click();
        return new BtlBranchesPage(driver);
    }
}