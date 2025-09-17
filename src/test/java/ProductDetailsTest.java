import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.ProductPage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.gucci.data.Sections.PRODUCT;
import static io.qameta.allure.Allure.step;

public class ProductDetailsTest extends BaseWebTest{

    @Test
    @DisplayName("Test case 8: verify all products and product detail page")
    @Owner("Aziz")
    @Tag("Test_case_8")
    public void verifyAllProductDetail(){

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
        step("verify that products list is visible", ()->{
            softAssertions.assertThat(productPage.listOfProducts.isDisplayed())
                    .as("Check list of products is visible")
                    .isTrue();
        });
        var productDetailsPage = productPage.clickViewProduct(6);
        step("Verify that user landed to product detail page", ()->{
        softAssertions.assertThat(productDetailsPage.writeYourReviewHeader.getText())
                .as("check header text")
                .isEqualTo("WRITE YOUR REVIEW");
        });
        step("verify that details is visible", ()->{
            softAssertions.assertThat(productDetailsPage.productName.isDisplayed())
                    .as("Check product name visibility")
                    .isTrue();

            softAssertions.assertThat(productDetailsPage.price.isDisplayed())
                    .as("Check product price visibility")
                    .isTrue();

            softAssertions.assertThat(productDetailsPage.brand.isDisplayed())
                    .as("Check product brand visibility")
                    .isTrue();
            softAssertions.assertThat(productDetailsPage.condition.isDisplayed())
                    .as("Check product condition visibility")
                    .isTrue();
            softAssertions.assertThat(productDetailsPage.category.isDisplayed())
                    .as("Check product category visibility")
                    .isTrue();
        });
        softAssertions.assertAll();

    }

    @Test
    @DisplayName("test case 21 add review on product")
    @Owner("Aziz")
    @Tag("Test_case_21")
    public void addReviewOnProduct(){

        SoftAssertions softAssertions = new SoftAssertions();

        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickProductBtn();
        step("Verify user is navigated to ALL PRODUCTS page successfully",()->{
            softAssertions.assertThat(productPage.allProductsHeader.getText())
                    .as("Header test")
                    .isEqualTo("ALL PRODUCTS");
        });
        var productDetailsPage = productPage.clickViewProduct(2);
        step("Verify 'Write Your Review' is visible",()->{
            softAssertions.assertThat(productDetailsPage.reviewHeader.isDisplayed())
                    .as("Check review header")
                    .isTrue();
        });
        productDetailsPage
                .inputEmail("aziz@gmail.com")
                .inputName("Aziz")
                .enterReview("Something")
                .clickSubmitBtn();
        step("Verify success message 'Thank you for your review.'",()->{
        softAssertions.assertThat(productDetailsPage.successMessageHidden.getText())
                .as("Check Success message")
                .isEqualTo("Thank you for your review.");
        });
    }
}
