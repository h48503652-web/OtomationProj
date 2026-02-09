package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BtlBreadcrumbsTest extends BaseTest {

    private HomePage homePage;
    @BeforeEach
    public void initPage() {
        homePage = new HomePage(driver);
    }

    @ParameterizedTest(name = "Test {index}: Navigation to {0}")
    @CsvSource({
            "ילדים, ילדים",
            "זקנה, זקנה",
            "אבטלה, אבטלה",
            "נכות, נכות",
            "מילואים, מילואים"
    })
    public void testBreadcrumbsNavigation(String subjectLinkText, String expectedBreadcrumb) {
        homePage.navigateToSubject(subjectLinkText);

        String currentBreadcrumbs = homePage.getBreadcrumbsText();
        System.out.println("Checking category: " + subjectLinkText);

        assertTrue(currentBreadcrumbs.contains(expectedBreadcrumb),
                "ה-Breadcrumb לא הכיל את המילה: " + expectedBreadcrumb);
    }
}