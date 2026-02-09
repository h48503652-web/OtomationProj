package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;

import java.time.Duration;

public class BtlSearchTest extends BaseTest  {
    @Test
    public void testSearchFunctionality() {

        HomePage homePage = new HomePage(driver);

        String searchTerm = "חישוב סכום דמי לידה ליום";
        homePage.search(searchTerm);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedHeader = "תוצאות חיפוש עבור " + searchTerm;

        WebElement resultHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'תוצאות חיפוש עבור') and contains(text(), '" + searchTerm + "')]")
        ));

        String actualText = resultHeader.getText();
        System.out.println("הכותרת שנמצאה באתר: " + actualText);

        Assertions.assertTrue(actualText.contains(expectedHeader),
                "הכותרת לא תואמת! ציפינו לראות: " + expectedHeader);
    }
}
