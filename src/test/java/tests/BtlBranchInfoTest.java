package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BranchDetailsPage;
import pages.BranchesPage;
import pages.HomePage;

import java.time.Duration;

public class BtlBranchInfoTest extends BaseTest{

    @Test
    public void testBranchDetails() {

        HomePage homePage = new HomePage(driver);
        BranchesPage branchesPage = homePage.goToBranches();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(), 'סניפים')]")));

        BranchDetailsPage branchDetailsPage = branchesPage.clickOnBranch("אשדוד");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[contains(text(), 'קבלת קהל')]")));


        boolean hasAddress = branchDetailsPage.isAddressDisplayed();
        Assertions.assertTrue(hasAddress, "כותרת 'כתובת' לא נמצאה בדף הסניף");

        boolean hasReception = branchDetailsPage.isReceptionDisplayed();
        Assertions.assertTrue(hasReception, "כותרת 'קבלת קהל' לא נמצאה בדף הסניף");

        boolean hasPhone = branchDetailsPage.isPhoneDisplayed();
        Assertions.assertTrue(hasPhone, "כותרת 'מענה טלפוני' לא נמצאה בדף הסניף");
    }
}
