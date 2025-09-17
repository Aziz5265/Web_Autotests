package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;


import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class ProductPage extends BasePage {

    public SelenideElement allProductsHeader = $x("//h2[text()='All Products']");

    public SelenideElement listOfProducts = $x("//div[@class='features_items']");

    public SelenideElement viewProdFirstBtn = $x("(//a[text()='View Product'])[1]");

    public SelenideElement inputSearchProduct = $x("//input[@name='search']");

    public SelenideElement featuresItemsForm = $(".features_items");

    public SelenideElement searchBtn = $x("//button[@id='submit_search']");

    public SelenideElement actualNameOfClothe = $x("//div[@class='productinfo text-center']/p");

    public SelenideElement searchedProductHeader = $x("//h2[text()='Searched Products']");

    public ElementsCollection searchProductList = featuresItemsForm.$$("col-sm-4");

    public SelenideElement continueShoppingBtn = $x("//button[text()='Continue Shopping']");

    public SelenideElement viewCartBtn = $x("//a[@href='/view_cart']/u[text()='View Cart']");

    public SelenideElement addToCartBtn = $x("(//a[@data-product-id='1'])[2]");

    public SelenideElement brandsTable = $x("//div[@class='brands_products']");

    public SelenideElement brandProductsHeader = $x("//h2[@class='title text-center']");

    public ElementsCollection searchedProductName = $$(".productinfo p");

    public ElementsCollection addToCartButtons = $$(".add-to-cart");

    public SelenideElement cartBtn =$x("(//a[@href='/view_cart'])[1]");

    ///input[@id='search_product']

    @Override
    public ProductPage waitForPageLoaded() {
        allProductsHeader.shouldBe(visible);
        return this;
    }

    @Step("click to view product by index")
    public ProductDetailsPage clickViewProduct(int index) {
        if (index < 1) {
            throw new IllegalArgumentException("Index должен быть >= 1");
        }
        $x("(//a[text()='View Product'])[" + index + "]").scrollTo().click();
        return new ProductDetailsPage(); // возвращаем новую страницу
    }

    @Step("input product name in searact field {0}")
    public ProductPage inputProductNameInSearchField(String productName) {
        elementManager.input(inputSearchProduct, productName)
                        .click(searchBtn);
        return this;
    }

    @Step("click search button")
    public ProductPage clickSearchBtn() {
        elementManager.click(searchBtn);
        return this;
    }

    @Step("Verify all the products related to search are visible")
    public ProductPage verifyAllSearchedProductsAreVisible(String productName) {
        for (SelenideElement element : searchProductList) {
            element.shouldHave(Condition.exactText(productName));
        }
        return this;
    }

    @Step("Click continue shopping button")
    public ProductPage clickContinueShoppingBtn() {
        elementManager.click(continueShoppingBtn);
        return this;
    }

    @Step("Click view cart button")
    public CartPage clickViewCartBtn() {
        viewCartBtn.shouldBe(visible, Duration.ofSeconds(10));
        elementManager.click(viewCartBtn);
        return Selenide.page(CartPage.class);
    }

    @Step("Find product by name")
    public SelenideElement findProductByName(String productName) {
        return $x("//div[@class='single-products'][.//div[@class='productinfo text-center']/p[text()='" + productName + "']]")
                .shouldBe(visible, Duration.ofSeconds(10));
    }

    @Step("Add to cart by product name: {productName}")
    public ProductPage addToCartByName(String productName) {
        // Находим продукт по имени
        SelenideElement product = findProductByName(productName);

        // ВЫПОЛНЯЕМ HOVER на продукт, чтобы показать overlay
        product.hover();

        // Ждем, пока кнопка в overlay станет видимой
        SelenideElement addToCartButton = $x("//p[text()='" + productName + "']" +
                "/ancestor::div[contains(@class,'single-products')]//div[contains(@class,'product-overlay')]//a[contains(@class,'add-to-cart')]")
                .shouldBe(visible, Duration.ofSeconds(5));

        // Кликаем через JavaScript для надежности
        Selenide.executeJavaScript("arguments[0].click();", addToCartButton);

        return this;
    }

    @Step("Get price of product {productName}")
    public String getPriceOfProduct(String productName) {
        SelenideElement product = findProductByName(productName);
        product.hover(); // обязательно hover для активации overlay
        return product.$(".productinfo h2, .overlay-content h2").getText();
    }
    @Step("Click to brand by name")
    public ProductPage clickToBrandByName(String brandName){
        elementManager.click( $x("//a[contains(normalize-space(.), '" + brandName + "')]"));
        return this;
    }
    @Step("input word in the search fireld")
    public ProductPage inputWordInSearchField(String word){
        elementManager.input(inputSearchProduct,word)
                .click(searchBtn);
        return this;
    }
    @Step("get all products name")
    public List<String> getAllSearchedProductsName(){
return searchedProductName.stream().map(SelenideElement::getText)
        .collect(Collectors.toList());
    }
    @Step("Add all products to cart")
    public ProductPage addAllProductsToCart(){
        ElementsCollection products = $$(".single-products");
        for (SelenideElement product : products) {
            product.scrollTo();

            // Наводим курсор на товар, чтобы показать overlay
            product.hover();

            // Находим кнопку добавления в корзину внутри конкретного товара
            SelenideElement addToCartBtn = product.$(".product-overlay .add-to-cart");

            // Ждем, пока кнопка станет видимой и кликаем
            addToCartBtn.shouldBe(visible, Duration.ofSeconds(5));

            // Используем JavaScript клик для надежности
            Selenide.executeJavaScript("arguments[0].click();", addToCartBtn);
            elementManager.click(continueShoppingBtn);
        }
        return this;
    }
    @Step("click cart button")
    public CartPage clickCartBtn(){
        elementManager.click(cartBtn);
        return Selenide.page(CartPage.class);
    }

}
