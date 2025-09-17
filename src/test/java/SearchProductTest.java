import com.codeborne.selenide.SelenideElement;
import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.ProductPage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.PRODUCT;
import static io.qameta.allure.Allure.step;

public class SearchProductTest extends BaseWebTest{

    @Test
    @DisplayName("Test Case 9: Search product")
    @Owner("Aziz")
    @Tag("Test_case_9")
    public void searchProductTest(){

        var productName = "Top";

        SoftAssertions softAssertions = new SoftAssertions();

        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(PRODUCT, ProductPage.class)
                .waitForPageLoaded();
        step("Verify that user in navigated yo all products page", ()-> {
            softAssertions.assertThat(productPage.allProductsHeader.getText())
                    .as("Check header text")
                    .isEqualTo("ALL PRODUCTS");
        });
        productPage.inputProductNameInSearchField(productName)
                .clickSearchBtn();
        step("Verify searched products is visible",()-> {
            softAssertions.assertThat(productPage.searchedProductHeader.getText().toLowerCase())
                    .as("Chech searched products header")
                    .isEqualTo("searched products");
        });
        step("verify all the products related to search are visible", ()-> {
            softAssertions.assertThat(productPage.searchProductList)
                    .as("Verify products is visible")
                    .allMatch(SelenideElement::isDisplayed);
        });
        softAssertions.assertAll();
    }
}
