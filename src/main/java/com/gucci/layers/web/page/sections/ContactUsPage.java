package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Step;

import java.net.ConnectException;

import static com.codeborne.selenide.Selenide.$x;

public class ContactUsPage extends BasePage<ContactUsPage> {

    public SelenideElement getInTouchHeader = $x("//h2[text()='Get In Touch']");

    public SelenideElement inputName = $x("//input[@name='name']");

    public SelenideElement inputEmail = $x("//input[@name='email']");

    public SelenideElement inputSubject = $x("//input[@name='subject']");

    public SelenideElement inputMessage = $x("//textarea[@name='message']");

    public SelenideElement inputFile = $x("//input[@name='upload_file']");

    public SelenideElement submitBtn = $x("//input[@name='submit']");

    public SelenideElement successMessageHeader = $x(
            "(//div[text()='Success! Your details have been submitted successfully.'])[1]");

    public SelenideElement homeBtn = $x("(//a[@href='/'])[2]");



    @Override
    public ContactUsPage waitForPageLoaded() {
    getInTouchHeader.shouldHave(Condition.text("Get In Touch"));
        return this;
    }
    @Step("Input name {0}")
    public ContactUsPage enterName(String name){
        elementManager.input(inputName, name);
        return this;
    }
    @Step("Input email {0}")
    public ContactUsPage enterEmail(String email){
        elementManager.input(inputEmail, email);
        return this;
    }
    @Step("Inupt subject {0}")
    public ContactUsPage enterSubject(String subjectText){
        elementManager.input(inputSubject, subjectText);
        return this;
    }
    @Step("Input message {0}")
     public ContactUsPage enterMessage(String message){
        elementManager.input(inputMessage,message);
        return this;
    }
    @Step("Upload file")
    public ContactUsPage uploadFile(String path){
        elementManager.input(inputFile, path);
        return this;
    }
    @Step("Click submit button")
    public ContactUsPage clickSubmit(){
        elementManager.click(submitBtn);
        return this;
    }
    @Step("click home button")
    public HomePage clickHomeBtn(){
        elementManager.click(homeBtn);
        return Selenide.page(HomePage.class);
    }
    @Step("Click Ok")
    public ContactUsPage clickAlertAccept(){
        alertHelper.acceptAlertIfPresented();
        return this;
    }
    @Step("verify success message is visible")
    public ContactUsPage verifySuccessMessageIsVisible(){
        successMessageHeader.shouldHave(Condition.text("Success! Your details have been submitted successfully."));
        return this;
    }
}
