package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BranchDetailsPage  extends BtlBasePage{

    @FindBy(xpath = "//label[contains(text(), 'כתובת')]")
    private WebElement addressLabel;

    @FindBy(xpath = "//label[contains(text(), 'קבלת קהל')]")
    private WebElement receptionLabel;

    @FindBy(xpath = "//label[contains(text(), 'מענה טלפוני')]")
    private WebElement phoneLabel;

    public BranchDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAddressDisplayed() {
        return addressLabel.isDisplayed();
    }

    public boolean isReceptionDisplayed() {
        return receptionLabel.isDisplayed();
    }

    public boolean isPhoneDisplayed() {
        return phoneLabel.isDisplayed();
    }

}
