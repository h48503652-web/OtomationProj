package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BranchesPage;
import pages.HomePage;

import java.time.Duration;

public class BtlBranchesTest extends BaseTest {

    @Test
    public void testNavigateToBranches() {

        HomePage homePage = new HomePage(driver);

        BranchesPage branchesPage = homePage.goToBranches();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(), 'סניפים וערוצי שירות')]")
        ));

        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains("snifim") || currentUrl.contains("Snifim"),
                "ה-URL לא מכיל את המילה snifim");

        String pageSource = driver.getPageSource();
        Assertions.assertTrue(pageSource.contains("סניפים וערוצי שירות"),
                "הכותרת לא נמצאה בדף");
    }
}
