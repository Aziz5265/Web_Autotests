import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.ContactUsPage;
import com.gucci.layers.web.page.sections.TestCasesPage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.CONTACTUS;
import static com.gucci.data.Sections.TEST_CASE;
import static io.qameta.allure.Allure.step;

public class TestCaseTest extends BaseWebTest{

    @Test
    @DisplayName("Test case 7: Contact us form")
    @Owner("Aziz")
    @Tag("Test_Case_7")
    public void verifyTestCasePage(){

        SoftAssertions softAssertions = new SoftAssertions();

        var testCasePAge = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(TEST_CASE, TestCasesPage.class)
                .waitForPageLoaded();
        step("Verify that user is navigated to test cases page successfully", ()-> {
            softAssertions.assertThat(testCasePAge.testCaseHeader.getText())
                    .as("Check header text")
                    .isEqualTo("TEST CASES");
        });
        softAssertions.assertAll();
    }
}
