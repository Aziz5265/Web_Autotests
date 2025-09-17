package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class ProductDetailsPage extends BasePage {

    public SelenideElement writeYourReviewHeader =$x("//a[@href='#reviews']");

    public SelenideElement productName = $x("//div[@class='product-information']/h2");

    public SelenideElement category = $x("//div[@class='product-information']//p[contains(text(),'Category')]");

    public SelenideElement price = $x("//div[@class='product-information']//span[contains(text(),'Rs.')]");

    public SelenideElement condition = $x("//div[@class='product-information']//b[contains(text(),'Condition')]");

    public SelenideElement brand = $x("//div[@class='product-information']//b[contains(text(),'Brand')]");

    public SelenideElement inputQuantityField = $x("//input[@id='quantity']");

    public SelenideElement addToCartBtn = $x("(//i[@class='fa fa-shopping-cart'])[2]");

    public SelenideElement viewCartBtn = $x("(//a[@href='/view_cart'])[2]");

    public SelenideElement yourNameInputField = $x("//input[@id='name']");

    public SelenideElement emailAddressInputField = $x("//input[@id='email']");

    public SelenideElement addReviewInputField = $x("//textarea[@id='review']");

    public SelenideElement submitButton = $x("//button[@id='button-review']");

    public SelenideElement successMessageHidden = $x("//span[text()='Thank you for your review.']");

    public SelenideElement reviewHeader = $x("//a[@href='#reviews']");

    @Override
    public ProductDetailsPage waitForPageLoaded() {
        writeYourReviewHeader.shouldHave(Condition.text("Write Your Review"));
        return this;
    }
    @Step("Input quantity {0}")
    public ProductDetailsPage inputQuantity(String quantity){
        elementManager.clearInput(inputQuantityField, quantity);
        return this;
    }
    @Step("click add to cart button")
    public ProductDetailsPage clickAddToCartBtn(){
        elementManager.click(addToCartBtn);
        return this;
    }
    @Step("Click view cart button")
    public CartPage clickViewCartBtn(){
        elementManager.click(viewCartBtn);
        return Selenide.page(CartPage.class);
    }
    @Step("Input name {0}")
    public ProductDetailsPage inputName(String name){
        elementManager.input(yourNameInputField, name);
        return this;
    }
    @Step("input email {0}")
    public ProductDetailsPage inputEmail(String email){
        elementManager.input(emailAddressInputField, email);
        return this;
    }
    @Step("Enter review {0}")
    public ProductDetailsPage enterReview(String review){
        elementManager.input(addReviewInputField, review);
        return this;
    }
    @Step("click submit button")
    public ProductDetailsPage clickSubmitBtn(){
        elementManager.click(submitButton);
        return this;
    }
    }
