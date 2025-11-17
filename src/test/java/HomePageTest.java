import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.CartPage;
import com.gucci.utils.WaitManager;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.gucci.data.Sections.CART;
import static io.qameta.allure.Allure.step;

public class HomePageTest extends BaseWebTest{

    @Test
    @DisplayName("Test case 10: verify subscription in home page")
    @Owner("Aziz")
    @Tag("Test_case_10")
    public void verifySubscriptionInHomePage(){

        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .scrollDownToFooter();
        step("verify text SUBSCRIPTION", ()->{
            softAssertions.assertThat(homePage.subscriptionHeader.getText())
                    .as("Verify text")
                    .isEqualTo("SUBSCRIPTION");
        });
        homePage
                .inputEmailSubscriptionField("aziz@gmail.com")
                .clickArrowBtn();
        step("verify  success message", ()-> {
            softAssertions.assertThat(homePage.subscriptionHeaderHidden.getText())
                    .as("verify success message")
                    .isEqualTo("You have been successfully subscribed!");
        });
    softAssertions.assertAll();
        WaitManager.pauseInSeconds(20);
    }
    @Test
    @DisplayName("Test case 11: verify subscription in cart page")
    @Owner("Aziz")
    @Tag("Test_Case_11")
    public void verifySubscriptionInCartPage(){

        SoftAssertions softAssertions = new SoftAssertions();

        var cartPage =  open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(CART, CartPage.class)
                .waitForPageLoaded()
                .scrollDownToFooter();
        step("verify text SUBSCRIPTION",()->{
            softAssertions.assertThat(cartPage.cartSubscriptionHeader.getText())
                    .as("Verify text")
                    .isEqualTo("SUBSCRIPTION");
        });
        cartPage
                .enterEmail("aziz@gmail.com")
                .clickArrowBtn();
        step("Verify success message is visible", ()->{
            softAssertions.assertThat(cartPage.cartSuccessHeaderHidden.getText())
                    .as("verify success message")
                    .isEqualTo("You have been successfully subscribed!");
        });
        softAssertions.assertAll();
    }
    @Test
    @DisplayName("Test case 22: add too cart from recoommended items")
    @Owner("Aziz")
    @Tag("Test_Case_22")
    public void addToCartFromRecommendedTest(){

        String item = "Summer White Top";
        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .scrollDownToFooter();
        step("Verify 'RECOMMENDED ITEMS' are visible",()->{
            softAssertions.assertThat(homePage.recommendedItems.getText())
                    .as("Check Header")
                    .isEqualTo("RECOMMENDED ITEMS");
        });
        var cartPage = homePage
                .clickAddToCartBtnRecommendedProduct(item)
                .clickViewCartBtn();
        step("Verify that product is displayed in cart page",()->{
            List<String> productNamesInCart = cartPage.productsInCart.texts();
            softAssertions.assertThat(productNamesInCart)
                    .as("Check that product '" + item + "' is present in cart")
                    .contains(item);
        });
    }
    @Test
    @DisplayName("Test case 25 : scroll up using arrow")
    @Owner("Aziz")
    @Tag("Test_Case_25")
    public void scrollUpUsingArrowTest(){
        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .scrollDownToFooter()
                .clickScrollUpBtn();
        step("Verify that page is scrolled up and " +
                "'Full-Fledged practice website for Automation Engineers' text is visible on screen",()->{
            softAssertions.assertThat(homePage.headerFullFledged.getText())
                    .as("Check header")
                    .isEqualTo("Full-Fledged practice website for Automation Engineers");
        });
    }
    @Test
    @DisplayName("Test case 26 : scroll up not using arrow")
    @Owner("Aziz")
    @Tag("Test_Case_26")
    public void scrollUpNotUsingArrowTest(){
        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .scrollDownToFooter()
                .scrollUpWithJS();
        step("Verify that page is scrolled up and " +
                "'Full-Fledged practice website for Automation Engineers' text is visible on screen",()->{
        softAssertions.assertThat(homePage.headerFullFledged.getText())
                .as("Check header text")
                .isEqualTo("Full-Fledged practice website for Automation Engineers");
    });

}
}
