package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(xpath = "//input[contains(@id, 'StopWorkDate')]")
    private WebElement stopWorkDateInput;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillFirstStep(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement dateInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name$='PiturimDate$Date']")
        ));

        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", dateInput);
        dateInput.click();
        dateInput.clear();
        dateInput.sendKeys(date);
        dateInput.sendKeys(Keys.TAB);

        WebElement ageLabel = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("label[id$='rdb_age_1_lbl']")
        ));
        js.executeScript("arguments[0].click();", ageLabel);
        clickContinue();
    }

    public void fillSalaries(String salaryAmount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("table[id$='IncomeGrid']")
        ));
        List<WebElement> salaryInputs = driver.findElements(By.cssSelector("input[id$='Txt_Sallary']"));

        for (WebElement input : salaryInputs) {
            if (input.isDisplayed()) {
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", input);
                input.clear();
                input.sendKeys(salaryAmount);
            }
        }
        clickContinue();
    }

    private void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@value='המשך'] | //input[@value='חשב'] | //button[contains(., 'המשך')] | //button[contains(., 'חשב')]")
        ));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", btn);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }
        btn.click();
    }

    public boolean areResultsDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // ניתן לו 15 שניות לחשב
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "סה\"כ"),
                    ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "תוצאת החישוב"),
                    ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "דמי אבטלה")
            ));
            return true;
        } catch (Exception e) {
            System.out.println("Time out: Results text not found on page.");
            System.out.println("Current URL: " + driver.getCurrentUrl());
            return false;
        }
    }
}