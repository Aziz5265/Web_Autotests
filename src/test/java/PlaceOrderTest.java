import com.codeborne.selenide.Condition;
import com.gucci.entities.PaymentGenerated;
import com.gucci.entities.UserGenerated;
import com.gucci.layers.web.page.auth.LoginPage;
import com.gucci.layers.web.page.auth.SignUpPage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.visible;
import static com.gucci.data.Sections.SIGN_IN_LOGIN;
import static io.qameta.allure.Allure.step;
import static java.lang.Thread.sleep;

public class PlaceOrderTest extends BaseWebTest {
    @Test
    @DisplayName("Test case 14: Place order: register while checkout")
    @Owner("Aziz")
    @Tag("Test_case_14")
    public void registerWhileCheckoutTest() throws InterruptedException {

        var paymentMock = PaymentGenerated.randomPayment();
        var firstUser = UserGenerated.randomUser();
        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickFirstProduct()
                .clickViewCartBtn()
                .waitForPageLoaded()
                .clickProceedToCheckoutBtn()
                .clickRegisterToProceed()
                .fillName(firstUser.getName())
                .fillEmail(firstUser.getEmail())
                .clickSignUpBtn(SignUpPage.class)
                .waitForPageLoaded()
                .signUpNewUser(firstUser)
                .waitForPageLoaded()
                .clickContinueBtn()
                .verifyLoggedAsUserNameVisible(firstUser.getName());
        var checkoutPage = homePage.clickCartBtn()
                .clickProceedToCheckoutBtn();
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.invoiceAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.deliveryAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });
        var paymentPage = checkoutPage.enterDescription("something");
        paymentPage.inputData(paymentMock)
                .clickPayBtn();
//        step("Verify success message 'Your order has been placed successfully!",()->{
//            paymetnPage.successMessage
//                    .shouldHave(Condition.exactText("Your order has been placed successfully!"));
//        });
//        sleep(5000);
        paymentPage.clickContinueBtn();
        var deleteAccountPage = homePage.clickDeleteBtn()
                .waitForPageLoaded();
        step("Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            softAssertions.assertThat(deleteAccountPage.accountDeletedHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Account Deleted!");
        });
    }

    @Test
    @DisplayName("Test case 15: Place order: Register before Checkout")
    @Owner("Aziz")
    @Tag("Test_Case_15")
    public void placeOrderRegiseterBeforeCheckoutTest() {

        SoftAssertions softAssertions = new SoftAssertions();

        var firstUser = UserGenerated.randomUser();
        var paymentMock = PaymentGenerated.randomPayment();

        // сохраняем homePage отдельно
        var homePage = open("", HomePage.class)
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
                .verifyLoggedAsUserNameVisible(firstUser.getName());

        var cartPage = homePage
                .clickFirstProduct()
                .clickViewCartBtn()
                .waitForPageLoaded();

        step("Verify that cart page is displayed", () -> {
            softAssertions.assertThat(cartPage.shoppintCartHeader.getText())
                    .as("Verify that cart page is displayed")
                    .isEqualTo("Shopping Cart");
        });

        var checkoutPage = cartPage
                .clickProceedToCheckoutBtn();

        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.invoiceAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });

        step("Verify Delivery Address", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.deliveryAddress.getText())
                    .as("Check that delivery address is correct")
                    .contains(expectedDetails);
        });

        var paymentPage = checkoutPage
                .enterDescription("Something")
                .inputData(paymentMock);

        var paymentDonePage = paymentPage
                .clickPayBtn();

        step("Verify success message 'Your order has been placed successfully!'", () -> {
            softAssertions.assertThat(paymentDonePage.orderPlacedMessage.getText())
                    .as("Verify success message")
                    .isEqualTo("Congratulations! Your order has been confirmed!");
        });
        var deleteAccountPage = homePage.clickDeleteBtn();
        step("Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            softAssertions.assertThat(deleteAccountPage.accountDeletedHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Account Deleted!");
        });
    }

    @Test
    @DisplayName("Tet case 16: place order: login before checkout")
    @Owner("Aziz")
    @Tag("Test_Case_16")
    public void placeOrderLoginBeforeCheckout() {

        SoftAssertions softAssertions = new SoftAssertions();

        var firstUser = UserGenerated.randomUser();
        var paymentMock = PaymentGenerated.randomPayment();

        var homePage = open("", HomePage.class)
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
                .loginUser(firstUser.getEmail(), firstUser.getPass(), HomePage.class)
                .verifyLoggedAsUserNameVisible(firstUser.getName())
                .clickFirstProduct();
        var cartPage = homePage.clickViewCartBtn()
                .waitForPageLoaded();
        step("Verify that cart page is displayed", () -> {
            softAssertions.assertThat(cartPage.shoppintCartHeader.getText())
                    .as("Verify that cart page is displayed")
                    .isEqualTo("Shopping Cart");
        });
        var checkoutPage = cartPage.clickProceedToCheckoutBtn();
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.invoiceAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });

        step("Verify Delivery Address", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.deliveryAddress.getText())
                    .as("Check that delivery address is correct")
                    .contains(expectedDetails);
        });
        var paymentPage = checkoutPage
                .enterDescription("Something")
                .inputData(paymentMock);

        var paymentDonePage = paymentPage
                .clickPayBtn();

        step("Verify success message 'Your order has been placed successfully!'", () -> {
            softAssertions.assertThat(paymentDonePage.orderPlacedMessage.getText())
                    .as("Verify success message")
                    .isEqualTo("Congratulations! Your order has been confirmed!");
        });
        var deleteAccountPage = homePage.clickDeleteBtn();
        step("Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            softAssertions.assertThat(deleteAccountPage.accountDeletedHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Account Deleted!");
        });
    }

    @Test
    @DisplayName("Test case 23: Verify address details in checkout page")
    @Owner("Aziz")
    @Tag("Test_Case_23")
    public void verifyAddressDetailsInCheckoutPage() {

        SoftAssertions softAssertions = new SoftAssertions();

        var firstUser = UserGenerated.randomUser();
        var paymentMock = PaymentGenerated.randomPayment();

        var cartPage = open("", HomePage.class)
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
                .addToCartByName("Men Tshirt")
                .clickViewCartBtn();
        step("Verify that cart page is displayed", () -> {
            softAssertions.assertThat(cartPage.shoppintCartHeader.getText())
                    .as("Check Header")
                    .isEqualTo("Shopping Cart");
        });
        var checkoutPage = cartPage.clickProceedToCheckoutBtn();
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.invoiceAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });

        step("Verify Delivery Address", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.deliveryAddress.getText())
                    .as("Check that delivery address is correct")
                    .contains(expectedDetails);
        });
        var deleteAccountPage = checkoutPage.clickDeleteBtn();
        step("Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            softAssertions.assertThat(deleteAccountPage.accountDeletedHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Account Deleted!");
        });
    }
    @Test
    @DisplayName("Test case 24: Download Invoice test")
    @Owner("Aziz")
    @Tag("Test_Case_24")
    public void downloadInvoiceTest() {
        var paymentMock = PaymentGenerated.randomPayment();
        var firstUser = UserGenerated.randomUser();
        SoftAssertions softAssertions = new SoftAssertions();

        var homePage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickFirstProduct()
                .clickViewCartBtn()
                .waitForPageLoaded()
                .clickProceedToCheckoutBtn()
                .clickRegisterToProceed()
                .fillName(firstUser.getName())
                .fillEmail(firstUser.getEmail())
                .clickSignUpBtn(SignUpPage.class)
                .waitForPageLoaded()
                .signUpNewUser(firstUser)
                .waitForPageLoaded()
                .clickContinueBtn()
                .verifyLoggedAsUserNameVisible(firstUser.getName());
        var checkoutPage = homePage.clickCartBtn()
                .clickProceedToCheckoutBtn();
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.invoiceAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });
        step("Verify Address Details and Review Your Order", () -> {
            List<String> expectedDetails = new ArrayList<>(List.of(
                    firstUser.getFirstName(),
                    firstUser.getLastName(),
                    firstUser.getAddress1(),
                    firstUser.getAddress2(),
                    firstUser.getCity(),
                    firstUser.getState(),
                    firstUser.getCity(),
                    firstUser.getCountry().toString(),
                    firstUser.getZipcode()
            ));
            softAssertions.assertThat(checkoutPage.deliveryAddress.getText())
                    .as("Check that company is present in billing address")
                    .contains(expectedDetails);
        });
        var paymentPage = checkoutPage.enterDescription("something");
        paymentPage.inputData(paymentMock);
        var paymentDonePage = paymentPage.clickPayBtn()
                .clickDownloadBtn();
        var deleteAccountPage = paymentDonePage.clickContinueBtn()
                .clickDeleteBtn();
        step("Verify 'ACCOUNT DELETED!' and click 'Continue' button", () -> {
            softAssertions.assertThat(deleteAccountPage.accountDeletedHeader.getText())
                    .as("Check Success Message")
                    .isEqualTo("Account Deleted!");

        });
    }
}
