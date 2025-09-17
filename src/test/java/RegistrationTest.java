import com.gucci.entities.UserGenerated;
import com.gucci.layers.web.page.auth.LoginPage;
import com.gucci.layers.web.page.auth.SignUpPage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.SIGN_IN_LOGIN;

public class RegistrationTest extends BaseWebTest {

    @Test
    @DisplayName("Test case 1: register user")
    @Owner("Aziz")
    @Tag("test_case_1")
     public void registerNewUserTest(){

        var firstUser = UserGenerated.randomUser();

         open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(SIGN_IN_LOGIN, LoginPage.class)
                .waitForPageLoaded()
                .fillName(firstUser.getName())
                .fillEmail(firstUser.getEmail())
                .clickSignUpBtn(SignUpPage.class)
                .waitForPageLoaded()
                .signUpNewUser(firstUser)
                .waitForPageLoaded()
                .clickContinueBtn()
                .verifyLoggedAsUserNameVisible(firstUser.getName())
                .clickDeleteBtn()
                .waitForPageLoaded()
                .clickContinueBtn();
    }
    @Test
    @DisplayName("")
    @Owner("Aziz")
    @Tag("Test_case_5")
    public void registerUserWithExistingEmail(){

        var firstUser = UserGenerated.randomUser();

        open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(SIGN_IN_LOGIN, LoginPage.class)
                .waitForPageLoaded()
                .fillName(firstUser.getName())
                .fillEmail(firstUser.getEmail())
                .clickSignUpBtn(SignUpPage.class)
                .waitForPageLoaded()
                .signUpNewUser(firstUser)
                .waitForPageLoaded()
                .clickContinueBtn()
                .clickLogoutBtn()
                .waitForPageLoaded()
                .fillName(firstUser.getName())
                .fillEmail(firstUser.getEmail())
                .clickSignUpBtn(LoginPage.class)
                .verifyEmailAdressAlreadyExistIsVisible();
    }
}
