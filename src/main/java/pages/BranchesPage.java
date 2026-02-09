package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BranchesPage extends BtlBasePage {
    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public BranchDetailsPage clickOnBranch(String cityName) {

        driver.findElement(By.partialLinkText(cityName)).click();
        return new BranchDetailsPage(driver);
    }
}
