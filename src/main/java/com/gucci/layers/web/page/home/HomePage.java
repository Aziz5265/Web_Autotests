package com.gucci.layers.web.page.home;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import com.gucci.layers.web.page.auth.SignUpPage;
import com.gucci.layers.web.page.auth.DeleteAccountPage;
import com.gucci.layers.web.page.auth.LoginPage;
import com.gucci.layers.web.page.sections.*;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class HomePage extends BasePage<HomePage> {

    public SelenideElement header = $(By.id("header"));

    public SelenideElement leftSideBar = $(".left-sidebar");

    public ElementsCollection brands = leftSideBar.$$x(".//div[@class='brands-name']//li");

    public SelenideElement homeOrange = $x("//a[@href='/' and contains(@style, 'orange')]");

    public SelenideElement signupLoginBtn = $x("//a[@href='/login']");

    public SelenideElement loggedInAsUsernameHeader = $x("//a[text()=' Logged in as ']");

    public SelenideElement deleteAccountBtn = $x("//a[@href ='/delete_account']");

    public SelenideElement logoutAccountBtn = $x("//a [@href='/logout'] ");

    public SelenideElement testCaseBtn = $x("(//a[@href='/test_cases'])[1]");

    public SelenideElement productBtn = $x("//a[@href='/products']");

    public SelenideElement inputSubscriptionEmail = $x("//input[@id='susbscribe_email']");

    public SelenideElement subscriptionArrowBtn = $("#subscribe");

    public SelenideElement subscriptionHeader = $x("//h2[text()='Subscription']");

    public SelenideElement subscriptionHeaderHidden = $x("//div[@class='alert-success alert']");

    public SelenideElement cartButton = $x("//a[@href='/view_cart']");

    public SelenideElement firstAddToCart = $x("(//a[@data-product-id])[1]");

    public SelenideElement viewCartBtn = $x("//a[@href='/view_cart']/u[text()='View Cart']");

    public SelenideElement continueShopping = $x("//button[text()='Continue Shopping']");

    public SelenideElement categoryTable = $x("//div[@id='accordian']");

    public SelenideElement womenCategory = $x("//a[@href='#Women']");

    public SelenideElement dressSubCategory = $x("//a[@href='/category_products/1']");

    public SelenideElement recommendedItems = $x("//h2[text()='recommended items']");

    public SelenideElement scrollUpBtn = $x("//a[@id='scrollUp']");

    public SelenideElement headerFullFledged = $x("//h2[text()='Full-Fledged practice website for Automation Engineers']");


    @Override
    public HomePage waitForPageLoaded() {
        homeOrange.shouldHave(Condition.attribute("style", "color: orange;"));
        return this;
    }

    @Step("Click delete account")
    public DeleteAccountPage clickDeleteBtn(){
        elementManager.click(deleteAccountBtn);
        return Selenide.page(DeleteAccountPage.class);
    }

    @Step("click sign up/login button")
    public LoginPage clickLoginSingUpBtn() {
        elementManager.click(signupLoginBtn);
        return Selenide.page(LoginPage.class);
    }

    @Step("Logged as user name label visible")
    public HomePage verifyLoggedAsUserNameVisible(String name) {
        loggedInAsUsernameHeader.shouldHave(text(name));
        return this;
    }

    @Step("switch between sections")
    public <T> T switchBetweenSection(String section, Class<T> pageClass) {
        SelenideElement sectionElement = header.$(By.xpath(".//ul[@class='nav navbar-nav']//a[normalize-space(text())='" + section + "']"));
        elementManager.click(sectionElement);
        try {
            return pageClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Не удалочь создасть экземпляр" + pageClass.getSimpleName(), e);
        }
    }

    public List<String> getBrandsName() {
        List<String> brandsList = new ArrayList<>();
        for (SelenideElement element : brands) {
            brandsList.add(elementManager.getText(element));
        }
        return brandsList;
    }
    @Step("click logout button")
    public LoginPage clickLogoutBtn(){
        elementManager.click(logoutAccountBtn);
        return Selenide.page(LoginPage.class);
    }
    @Step("click test case button")
    public TestCasesPage clickTestCaseBtn(){
        elementManager.click(testCaseBtn);
        return Selenide.page(TestCasesPage.class);
    }
    @Step("click product button")
    public ProductPage clickProductBtn(){
        elementManager.click(productBtn);
        return Selenide.page(ProductPage.class);
    }
    @Step("Scroll down to footer")
    public HomePage scrollDownToFooter(){
        elementManager.scrollDownToFooter();
        return this;
    }
    @Step("Input email in Sub")
    public HomePage inputEmailSubscriptionField(String email){
        elementManager.input(inputSubscriptionEmail,email);
        return this;
    }
    @Step("Click arrow button")
    public HomePage clickArrowBtn(){
        elementManager.click(subscriptionArrowBtn);
        return this;
    }
    @Step("Click any view product")
    public ProductDetailsPage clickAnyViewProduct(){
        int randomIndex = ThreadLocalRandom.current().nextInt(1,35);

        String xpath = "(//i[@class='fa fa-plus-square'])[" + randomIndex + "]";
        elementManager.click($x(xpath));
        return Selenide.page(ProductDetailsPage.class);
    }
    @Step("Click first add product")
    public HomePage clickFirstProduct(){
        firstAddToCart.hover();
        Selenide.executeJavaScript("arguments[0].click();", $$("a[data-product-id]")
                .filter(Condition.visible).first());
        return this;
    }
    @Step("Click cart button")
    public CartPage clickCartBtn(){
        elementManager.click(cartButton);
        return Selenide.page(CartPage.class);
    }
    @Step("Click view cart button")
    public CartPage clickViewCartBtn() {
        viewCartBtn.shouldBe(visible, Duration.ofSeconds(10));
        elementManager.click(viewCartBtn);
        return Selenide.page(CartPage.class);
    }
    @Step("Click add product by name")
    public HomePage clickProductByName(String productName) {
        // Находим карточку продукта по имени
        SelenideElement productCard = $$("div.single-products").find(
                text(productName)
        );

        // Наводим курсор на продукт
        productCard.hover();

        // Кликаем по кнопке "Add to cart" внутри этой карточки
        Selenide.executeJavaScript("arguments[0].click();",
                productCard.$("a.add-to-cart")
        );

        return this;
    }
    @Step("Click continue shoppint button")
    public HomePage clickContinueShoppintBth(){
        elementManager.click(continueShopping);
        return this;
    }
    @Step("click women category")
    public HomePage clickWomenCategory(){
        elementManager.click(womenCategory);
        return this;
    }
    @Step("click dress sub category")
    public CategoryProductsPage clickDressCategory(){
        elementManager.click(dressSubCategory);
        return Selenide.page(CategoryProductsPage.class);
    }
    @Step("Click add to cart recommended item")
    public HomePage clickAddToCartBtnRecommendedProduct(String productName){
        SelenideElement productBlock = $$(".recommended_items .productinfo")
                .findBy(text(productName));
        elementManager.click(productBlock.$(".add-to-cart"));
        return this;
    }
    @Step("Find product by name")
    public SelenideElement findProductByName(String productName) {
        return $x("//div[@class='single-products'][.//div[@class='productinfo text-center']/p[text()='" + productName + "']]")
                .shouldBe(visible, Duration.ofSeconds(10));
    }

    @Step("Add to cart by product name: {productName}")
    public HomePage addToCartByName(String productName) {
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
    @Step("Click scroll up button")
    public HomePage clickScrollUpBtn(){
        elementManager.click(scrollUpBtn);
        return this;
    }
    @Step("Scroll up ")
    public HomePage scrollUpWithJS(){
        executeJavaScript("window.scrollTo(0, 0);");
        return this;
    }
}
