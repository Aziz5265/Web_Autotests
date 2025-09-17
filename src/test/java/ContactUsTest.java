import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.ContactUsPage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.CONTACTUS;
import static io.qameta.allure.Allure.step;

public class ContactUsTest extends BaseWebTest {

    @Test
    @DisplayName("Test case 6: Contact us form")
    @Owner("Aziz")
    @Tag("Test_Case_6")
    public void ContactUsFormTest() {

        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(CONTACTUS, ContactUsPage.class)
                .waitForPageLoaded()
                .enterName("Aziz")
                .enterEmail("Aziz@gmail.com")
                .enterSubject("Math")
                .enterMessage("Message")
                .uploadFile("D:\\QA\\Last builds\\Screenshot_1.png")
                .clickSubmit()
                .clickAlertAccept();
        step("Verify success message", () -> {
            softAssertions.assertThat(homePage.successMessageHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Success! Your details have been submitted successfully.");
        });
        softAssertions.assertAll();
        homePage.clickHomeBtn();
    }
}
