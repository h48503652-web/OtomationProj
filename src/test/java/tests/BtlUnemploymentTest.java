package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.UnemploymentCalculatorPage;
import pages.UnemploymentInfoPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BtlUnemploymentTest extends BaseTest{
    @Test
    public void testUnemploymentCalculator() {
        HomePage homePage = new HomePage(driver);

        UnemploymentInfoPage infoPage = homePage.navigateToUnemployment();

        UnemploymentCalculatorPage calcPage = infoPage.clickToCalculator();

        LocalDate oneMonthAgo = LocalDate.now().minusMonths(1);
        String dateString = oneMonthAgo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println("Testing with date: " + dateString);

        calcPage.fillFirstStep(dateString);

        calcPage.fillSalaries("10000");

        boolean resultsOK = calcPage.areResultsDisplayed();
        Assertions.assertTrue(resultsOK, "לא כל נתוני התוצאות (שכר יומי, דמי אבטלה ליום/חודש) הופיעו בדף");
    }
}
