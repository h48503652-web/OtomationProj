package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UnemploymentInfoPage extends BtlBasePage {

    public UnemploymentInfoPage(WebDriver driver) {
        super(driver);
    }

    public UnemploymentCalculatorPage clickToCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
        }

        WebElement mainCalcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, 'AvtCalcIndex')]")
        ));
        mainCalcLink.click();
        WebElement specificCalcLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, 'AvtalaCalcNew.aspx')]")
        ));

        specificCalcLink.click();
        return new UnemploymentCalculatorPage(driver);
    }
}