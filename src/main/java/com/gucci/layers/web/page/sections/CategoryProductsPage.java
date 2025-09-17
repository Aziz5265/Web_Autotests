package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class CategoryProductsPage extends BasePage {

    public SelenideElement categoryProductsHeader = $x("//h2[@class='title text-center']");

    public SelenideElement menCategory = $x("//a[@href='#Men']");

    public SelenideElement jeansSubCategory = $x("//a[@href='/category_products/6']");

    @Override
    public CategoryProductsPage waitForPageLoaded() {
        return this;
    }
    @Step("Click on any sub-category of men category")
    public CategoryProductsPage clickJeansSubCategory(){
        elementManager
                .click(menCategory)
                .click(jeansSubCategory);
        return this;
    }
}
