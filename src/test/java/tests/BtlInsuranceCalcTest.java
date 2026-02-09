package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.InsuranceCalculatorPage;
import pages.InsuranceInfoPage;


public class BtlInsuranceCalcTest extends BaseTest {

    @Test
    public void testYeshivaStudentCalculator() {
        HomePage homePage = new HomePage(driver);

        InsuranceInfoPage infoPage = homePage.navigateToInsuranceInfo();


        Assertions.assertTrue(infoPage.isPageTitleCorrect(), "לא הגענו לדף דמי ביטוח לאומי");

        InsuranceCalculatorPage calculatorPage = infoPage.clickToCalculator();

        Assertions.assertTrue(calculatorPage.verifyCalculatorTitle(), "כותרת המחשבון לא תואמת");

        String randomDate = DateUtils.generateRandomDateOfBirth(18, 70);
        System.out.println("Testing with date of birth: " + randomDate);

        calculatorPage.fillStepOne(randomDate, "זכר");

        Assertions.assertTrue(calculatorPage.verifyStepTwoReached(), "לא עברנו לצעד 2");
        calculatorPage.fillStepTwoAndFinish();

        Assertions.assertTrue(calculatorPage.verifyFinalStepReached(), "לא הגענו לדף התוצאות");
        Assertions.assertTrue(calculatorPage.isResultTextPresent("48"), "לא נמצא סכום 48 שח לביטוח לאומי");
        Assertions.assertTrue(calculatorPage.isResultTextPresent("123"), "לא נמצא סכום 123 שח לביטוח בריאות");
        Assertions.assertTrue(calculatorPage.isResultTextPresent("171"), "לא נמצא סכום כולל של 171 שח");
    }
}
