package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class PaymentDonePage extends BasePage {

    public SelenideElement orderPlacedMessage = $x
            ("//p[text()='Congratulations! Your order has been confirmed!']");

    public SelenideElement downloadInvoiceBtn = $x("//a[text()='Download Invoice']");

    SelenideElement continueBtn = $x("//a[@data-qa='continue-button']");


    @Override
    public PaymentDonePage waitForPageLoaded() {
        orderPlacedMessage.shouldHave(Condition.text("Congratulations! Your order has been confirmed!"));
        return this;
    }
    @Step("click download button")
    public PaymentDonePage clickDownloadBtn(){
        elementManager.click(downloadInvoiceBtn);
        return this;
    }
    @Step("Click continue button")
    public HomePage clickContinueBtn(){
        elementManager.click(continueBtn);
        return Selenide.page(HomePage.class);
    }

}
