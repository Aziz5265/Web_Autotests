package com.gucci.layers.web.page.auth;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class LoginPage extends BasePage<LoginPage> {

    public SelenideElement incorrectCredHeader = $x("//p[text()='Your email or password is incorrect!']");

    public SelenideElement loginToYourAccountHeader = $x("//h2[text()='Login to your account']");

    public SelenideElement signUpHeaderIsVisible = $x("//h2[text()='New User Signup!']");

    public SelenideElement signUpName = $x("//input[@name='name']");

    public SelenideElement signUpEmail = $x("//input[@data-qa='signup-email']");

    public SelenideElement signUpButton = $x("//button[@data-qa='signup-button']");

    public SelenideElement loginEmailInput = $x("//input[@data-qa='login-email']");

    public SelenideElement loginPasswordInput = $x("//input[@data-qa='login-password']");

    public SelenideElement loginButton = $x("//button[@data-qa='login-button']");

    public SelenideElement userAlreadyExistError = $x("//p[text()='Email Address already exist!']");

    @Override
    public LoginPage waitForPageLoaded() {
        loginToYourAccountHeader.shouldHave(Condition.exactText("Login to your account"));
        return this;
    }
    @Step("input user name {0}")
    public LoginPage fillName(String name){
        elementManager.input(signUpName, name);
        return this;
    }
    @Step("input user email {0}")
    public LoginPage fillEmail(String email){
        elementManager.input(signUpEmail, email);
        return this;
    }
    @SuppressWarnings("unchecked")
    @Step("click sign up button")
    public <T extends BasePage<T>> T clickSignUpBtn(Class<T> nextPageClass){
        elementManager.click(signUpButton);
        return Selenide.page(nextPageClass);
    }
    @Step("Login User")
    public <T extends BasePage<T>> T loginUser(String email, String pass, Class<T> nextPageClass) {
        elementManager.input(loginEmailInput, email)
                .input(loginPasswordInput, pass)
                .click(loginButton);
        return Selenide.page(nextPageClass);
    }
    @Step("Incorrect header is visible")
    public LoginPage verifyIncorrectCredHeaderIsVisible(){
        incorrectCredHeader.shouldHave(Condition.text("Your email or password is incorrect!"));
        return this;
    }
    @Step("Email address already exist error")
    public LoginPage verifyEmailAdressAlreadyExistIsVisible(){
        userAlreadyExistError.shouldHave(Condition.text("Email Address already exist!"));
        return this;
    }

}
