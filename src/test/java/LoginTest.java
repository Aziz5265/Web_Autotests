import com.gucci.entities.UserGenerated;
import com.gucci.layers.web.page.auth.LoginPage;
import com.gucci.layers.web.page.auth.SignUpPage;
import com.gucci.layers.web.page.home.HomePage;
import com.gucci.utils.WaitManager;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.SIGN_IN_LOGIN;

public class LoginTest extends BaseWebTest{


    @Test
    @DisplayName("Test case 2: login with correct credentials")
    @Owner("Aziz")
    @Tag("Test_case_2")
    public void loginWithCorrectCred(){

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
                .loginUser(firstUser.getEmail(),firstUser.getPass(),HomePage.class)
                .verifyLoggedAsUserNameVisible(firstUser.getName())
                .clickDeleteBtn()
                .waitForPageLoaded()
                .clickContinueBtn();
        WaitManager.pauseInSeconds(30);
    }

    @Test
    @DisplayName("Test case 3: login with incorrect credentials")
    @Owner("Aziz")
    @Tag("Test_case_3")
    public void loginWithIncorrectCred(){

        var firsUser = UserGenerated.randomUser();

        open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(SIGN_IN_LOGIN, LoginPage.class)
                .waitForPageLoaded()
                .loginUser("fasdfsaf@gmail.com", "ffasdfsa", LoginPage.class)
                .verifyIncorrectCredHeaderIsVisible();
        WaitManager.pauseInSeconds(20);
    }

    @Test
    @DisplayName("Test case 4: logout user account")
    @Owner("Aziz")
    @Tag("Test_case_4")
    public void loginAndLogoutUserAccount(){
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
                .waitForPageLoaded();
    }


}
