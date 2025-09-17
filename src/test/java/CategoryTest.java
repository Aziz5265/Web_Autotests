import com.codeborne.selenide.WebDriverRunner;
import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;

public class CategoryTest extends BaseWebTest{
    @Test
    @DisplayName("Test case 18: view category products")
    @Owner("Aziz")
    @Tag("Test_Case_18")
    public void viewCategoryProductsTest(){

        SoftAssertions softAssertions = new SoftAssertions();


        var homePage = open("", HomePage.class)
                .waitForPageLoaded();
        step("Verify that categories are visible on left side bar",()->{
            softAssertions.assertThat(homePage.categoryTable.getText())
                    .as("Check text")
                    .contains("Women","Men","Kids");
        });
        var categoryProductsPage = homePage
                .clickWomenCategory()
                .clickDressCategory();
        step("Verify that category page is displayed",()->{
            String currentURL = WebDriverRunner.url();
            softAssertions.assertThat(currentURL)
                    .as("Check URL of category page")
                    .contains("/category_products");
        });
        step("Verify that text 'WOMEN - TOPS PRODUCTS'",()->{
            softAssertions.assertThat(categoryProductsPage.categoryProductsHeader.getText())
                    .as("Check text in header")
                    .isEqualTo("Women - Dress Products");
        });
        categoryProductsPage.clickJeansSubCategory();
        step("Verify that user is navigated to that category page",()->{
            softAssertions.assertThat(categoryProductsPage.categoryProductsHeader.getText())
                    .as("check text in header")
                    .isEqualTo("Men - Jeans Products");
        });
    }
}
