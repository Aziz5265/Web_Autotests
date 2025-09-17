package com.gucci.layers.web.page.auth;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$x;

public class DeleteAccountPage extends BasePage {

    public SelenideElement accountDeletedHeader = $x("//b[text()='Account Deleted!']");

    public SelenideElement continueBtn = $x("//a[@data-qa='continue-button']");

    @Override
    public DeleteAccountPage waitForPageLoaded() {
        accountDeletedHeader.shouldHave(Condition.exactText("Account Deleted!"), Duration.ofSeconds(15));
        return this;
    }
    @Step("Click continue button")
    public HomePage clickContinueBtn(){
        elementManager.click(continueBtn);
        return Selenide.page(HomePage.class);
    }
}
