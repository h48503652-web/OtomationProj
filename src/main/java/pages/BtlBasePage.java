package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public abstract class BtlBasePage extends BasePage {

    @FindBy(id = "TopQuestions")
    protected WebElement searchInput;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    protected WebElement searchButton;

    @FindBy(id = "ctl00_Topmneu_BranchesHyperLink")
    protected WebElement branchesButton;


    public BtlBasePage(WebDriver deriver) {
        super(deriver);
    }

    public void clickMainMenu(MainMenu menu) {

        String xpathExpression = "//nav//a[contains(text(), '" + menu.getTitle() + "')]";
        WebElement menuItem = driver.findElement(By.xpath(xpathExpression));
        menuItem.click();
    }

    public void clickSubMenu(String subMenuText) {
        driver.findElement(By.partialLinkText(subMenuText)).click();
    }


    public void search(String text) {
        searchInput.clear();
        searchInput.sendKeys(text);
        searchButton.click();
    }

    public BranchesPage goToBranches() {
        branchesButton.click();
        return new BranchesPage(driver);
    }


}
