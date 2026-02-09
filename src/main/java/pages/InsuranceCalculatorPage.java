package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InsuranceCalculatorPage extends BtlBasePage {

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(xpath = "//input[@type='text' and contains(@id, 'BirthDate')]")
    private WebElement birthDateInput;

    @FindBy(xpath = "//input[@value='המשך'] | //button[contains(text(), 'המשך')]")
    private WebElement continueButton;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyCalculatorTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.textToBePresentInElement(pageTitle, "חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד"));
    }

    public void fillStepOne(String dateOfBirth, String gender) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement genderOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(., '" + gender + "')]")
        ));
        genderOption.click();

        WebElement yeshivaOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(., 'תלמיד ישיבה')]")
        ));
        yeshivaOption.click();
        wait.until(ExpectedConditions.visibilityOf(birthDateInput));
        birthDateInput.clear();
        birthDateInput.sendKeys(dateOfBirth);
        birthDateInput.sendKeys(Keys.TAB);

        clickContinue();
    }

    public boolean verifyStepTwoReached() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'קצבת נכות')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void fillStepTwoAndFinish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement noLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(@class, 'NechutList')]//label[contains(text(), 'לא')]")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", noLabel);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        noLabel.click();

        clickContinue();
    }

    private void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@value='המשך'] | //button[contains(text(), 'המשך')]")
        ));
        Actions actions = new Actions(driver);
        actions.moveToElement(btn).click().perform();
    }

    public boolean verifyFinalStepReached() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(., 'תוצאות החישוב')] | //*[contains(., 'סך הכל')]")
            ));
            return true;
        } catch (Exception e) {
            System.out.println("נכשל בהמתנה לתוצאות. ה-URL הנוכחי: " + driver.getCurrentUrl());
            return false;
        }
    }

    public String getTotalAmount() {
        WebElement totalElement = driver.findElement(By.xpath("//*[contains(text(), 'סך הכל')]/..//*[contains(@class, 'sum') or contains(text(), 'ש\"ח')]"));
        return totalElement.getText();
    }

    public boolean isResultTextPresent(String text) {
        return driver.getPageSource().contains(text);
    }
}
