package com.gucci.layers.web.page.sections;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.BasePage;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class TestCasesPage extends BasePage {

    public SelenideElement testCaseHeader = $x("//b[text()='Test Cases']");


    @Override
    public TestCasesPage waitForPageLoaded() {
        testCaseHeader.shouldHave(Condition.text("Test Cases"));
        return this;
    }
}
