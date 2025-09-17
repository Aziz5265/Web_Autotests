package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.auth.DeleteAccountPage;
import com.gucci.layers.web.page.auth.LoginPage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class CheckoutPage extends BasePage {

    public SelenideElement invoiceAddress = $("#address_invoice");

    public SelenideElement deliveryAddress = $("#address_delivery");

    public SelenideElement addressDetailsHeader = $x("//h2[@class='heading' and text()='Address Details']");

    public SelenideElement descriptionArea = $x("//textarea");

    public SelenideElement placeOrderBtn = $x("//a[@href='/payment']");

    public SelenideElement registerLoginToProceed = $x("(//a[@href='/login'])[2]");

    public SelenideElement deleteAccountBtn = $x("//a[@href ='/delete_account']");

    @Override
    public CheckoutPage waitForPageLoaded() {
        addressDetailsHeader.shouldHave(Condition.text("Address Details"));
        return this;
    }
    @Step("Enter description in comment text area and click place order")
    public PaymentPage enterDescription(String message){
        elementManager.input(descriptionArea, message)
                .click(placeOrderBtn);
        return Selenide.page(PaymentPage.class);
    }
    @Step("Click register to proceed checkout")
    public LoginPage clickRegisterToProceed(){
        elementManager.click(registerLoginToProceed);
        return Selenide.page(LoginPage.class);
    }
    @Step("Click delete account")
    public DeleteAccountPage clickDeleteBtn(){
        elementManager.click(deleteAccountBtn);
        return Selenide.page(DeleteAccountPage.class);
    }
}
