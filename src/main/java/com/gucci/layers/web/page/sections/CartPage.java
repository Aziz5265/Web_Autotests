package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.auth.LoginPage;
import io.qameta.allure.Step;
import lombok.extern.java.Log;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.*;

public class CartPage extends BasePage {

    public SelenideElement shoppintCartHeader = $x("//li[@class='active']");

    public SelenideElement subscriptionEmail = $x("//input[@id='susbscribe_email']");

    public SelenideElement cartSubscribeBtn = $("#subscribe");

    public SelenideElement cartSubscriptionHeader = $x("//h2[text()='Subscription']");

    public SelenideElement cartSuccessHeaderHidden = $x("//div[@class='alert-success alert']");

    public SelenideElement quantityThatShowedInCart = $x("//td[@class='cart_quantity']/button");

    public SelenideElement proceedToCheckoutBtn =$x("//a[@class='btn btn-default check_out']");

    public SelenideElement cartTable = $x("//table[@id='cart_info_table']");

    public SelenideElement loginBtn = $x("//a[@href='/login']");

    public ElementsCollection productsInCart = $$("table#cart_info_table tbody .cart_description h4 a");


    @Override
    public CartPage waitForPageLoaded() {
        shoppintCartHeader.shouldBe(Condition.visible);
        return this;
    }

    @Step("Scroll down to footer")
    public CartPage scrollDownToFooter() {
        elementManager.scrollDownToFooter();
        return this;
    }

    @Step("enter email")
    public CartPage enterEmail(String email) {
        elementManager.input(subscriptionEmail, email);
        return this;
    }

    @Step("click arrow button")
    public CartPage clickArrowBtn() {
        elementManager.click(cartSubscribeBtn);
        return this;
    }

    @Step("Get all product total prices from cart")
    public List<String> getAllProductTotalPricesInCart() {
        return $$("td.cart_total p.cart_total_price")
                .texts();
    }

    @Step("Get all product quantities from cart")
    public List<String> getAllProductQuantitiesInCart() {
        return $$("td.cart_quantity button")
                .asFixedIterable()
                .stream()
                .map(SelenideElement::getText)  // Берем ТЕКСТ из кнопки
                .collect(Collectors.toList());
    }

    @Step("Get all product prices from cart")
    public List<String> getAllProductPricesInCart() {
        return $$("td.cart_price p")
                .texts();
    }

    @Step("Get all product names from cart")
    public List<String> getAllProductNamesInCart() {
        return $$("td.cart_description h4 a")  // Только ссылки в названиях продуктов
                .texts();
    }
    @Step("Click proceed to checkout button")
    public CheckoutPage clickProceedToCheckoutBtn(){
        elementManager.click(proceedToCheckoutBtn);
        return Selenide.page(CheckoutPage.class);
    }
    @Step("Delete product from cart by name")
    public CartPage deleteProductFromCartByName(String productName){
            $x("//tr[.//h4/a[text()='" + productName + "']]//a[contains(@class,'cart_quantity_delete')]")
                    .click();
            return this;
        }
        @Step("click login button")
    public LoginPage clickLoginBtn(){
        elementManager.click(loginBtn);
        return Selenide.page(LoginPage.class);
        }
    }
