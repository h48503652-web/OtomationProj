package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BtlBasePage {

    public HomePage(WebDriver deriver) {
        super(deriver);
    }

    public InsuranceInfoPage navigateToInsuranceInfo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement mainMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(), 'דמי ביטוח')]")
        ));
        mainMenu.click();
        WebElement subMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'דמי ביטוח לאומי')]")
        ));
        subMenu.click();

        return new InsuranceInfoPage(driver);
    }

    public UnemploymentInfoPage navigateToUnemployment() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement benefitsMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'קצבאות והטבות')]")
        ));
        benefitsMenu.click();
        WebElement unemploymentLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(), 'אבטלה')]")
        ));
        unemploymentLink.click();

        return new UnemploymentInfoPage(driver);
    }

    public void navigateToSubject(String subjectName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement mainCategory = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'קצבאות והטבות')]")
        ));
        mainCategory.click();
        WebElement subjectLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), '" + subjectName + "')]")
        ));
        subjectLink.click();
    }

    public String getBreadcrumbsText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement breadcrumb = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".breadcrumb, .breadcrumbs, #ctl00_PlaceHolderMain_BreadCrumbs_map")
        ));

        return breadcrumb.getText();
    }
}
