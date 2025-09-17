package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.entities.Payment;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class PaymentPage extends BasePage {

public SelenideElement paymentHeader = $x("//h2[@class='heading' and text()='Payment']");

public SelenideElement inputNameOnCardField = $x("//input[@name='name_on_card']");

public SelenideElement inputCardNumberField = $x("//input[@name='card_number']");

public SelenideElement inputCvcField = $x("//input[@name='cvc']");

public SelenideElement inputExpirationField = $x("//input[@name='expiry_month']");

public SelenideElement inputExpiryYearField = $x("//input[@name='expiry_year']");

public SelenideElement successMessage = $x("//div[@class='alert-success alert' " +
            "and text()='Your order has been placed successfully!']");

public SelenideElement confirmAndPay = $x("//button[@class='form-control btn btn-primary submit-button']");

SelenideElement continueBtn = $x("//a[@data-qa='continue-button']");


    @Override
    public PaymentPage waitForPageLoaded() {
        paymentHeader.shouldHave(Condition.text("Payment"));
        return this;
    }
    @Step("enter payment details")
    public PaymentPage inputData(Payment payment){
        elementManager.input(inputNameOnCardField,payment.getNameOnCard())
                .input(inputCardNumberField,payment.getCardNumber())
                .input(inputCvcField,payment.getCvcCode())
                .input(inputExpirationField, payment.getExpirationMonth())
                .input(inputExpiryYearField, payment.getExpirationYear());
        return this;
    }
    @Step("Click pay button")
    public PaymentDonePage clickPayBtn(){
        elementManager.click(confirmAndPay);
        return Selenide.page(PaymentDonePage.class);
    }
    @Step("Click continue button")
    public HomePage clickContinueBtn(){
        elementManager.click(continueBtn);
        return Selenide.page(HomePage.class);
    }
}
