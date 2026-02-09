package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BtlInsurancePage extends BtlBasePage {

    // בתוך BtlInsurancePage.java
    @FindBy(xpath = "//h1 | //h2[contains(@class, 'title')]")
    private WebElement mainHeader;

    // שימוש ב-XPath שמחפש את הקישור למחשבון בצורה גמישה
    @FindBy(xpath = "//a[contains(@href, 'BituahCalc') or contains(text(), 'מחשבון')]")
    private WebElement calculatorLink;

    public String getHeaderText() {
        // מחכה שהכותרת תופיע ותכיל טקסט
        wait.until(ExpectedConditions.visibilityOf(mainHeader));
        return mainHeader.getText().trim();
    }
    public BtlInsurancePage(WebDriver driver) {
        super(driver);
    }
    public void clickToOpenCalculator() {
        wait.until(ExpectedConditions.elementToBeClickable(calculatorLink)).click();
    }
}