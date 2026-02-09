package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InsuranceInfoPage extends BtlBasePage {

    public InsuranceInfoPage(WebDriver deriver) {
        super(deriver);
    }


    public boolean isPageTitleCorrect() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//h1[contains(., 'דמי ביטוח לאומי')]")
            ));

            return title.isDisplayed();
        } catch (Exception e) {
            System.out.println("לא נמצאה הכותרת! ה-URL הוא: " + driver.getCurrentUrl());
            return false;
        }
    }

    public InsuranceCalculatorPage clickToCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement calcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(., 'מחשבון לחישוב דמי הביטוח')]")
        ));

        Actions actions = new Actions(driver);
        actions.moveToElement(calcLink).perform();

        calcLink.click();

        return new InsuranceCalculatorPage(driver);
    }
}
