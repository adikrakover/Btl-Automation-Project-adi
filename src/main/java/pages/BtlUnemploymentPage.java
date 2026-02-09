package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BtlUnemploymentPage extends BtlBasePage {

    @FindBy(id = "TerminationDate") // תאריך הפסקת עבודה
    private WebElement terminationDateField;

    @FindBy(id = "Age") // גיל
    private WebElement ageField;

    @FindBy(id = "btnNext") // כפתור המשך
    private WebElement nextButton;

    // אלמנטים בדף התוצאות
    @FindBy(id = "AverageDailyWage")
    private WebElement avgDailyWageResult;

    @FindBy(id = "DailyUnemploymentBenefits")
    private WebElement dailyBenefitsResult;

    public BtlUnemploymentPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void fillInitialDetails(String date, String age) {
        terminationDateField.sendKeys(date);
        ageField.sendKeys(age);
        nextButton.click();
    }

    public boolean isResultsPageDisplayed() {
        return avgDailyWageResult.isDisplayed();
    }
}