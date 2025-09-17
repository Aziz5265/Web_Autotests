import com.gucci.layers.web.page.home.HomePage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;

public class CartTest extends BaseWebTest{
    @Test
    @DisplayName("Test Case 13: Verify product quantity in cart")
    @Owner("Aziz")
    @Tag("Test_Case_13")
    public void verifyProductQuantityInCart(){

        SoftAssertions softAssertions = new SoftAssertions();

        var productDetailsPage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickAnyViewProduct();
        step("verify product detail is opened", ()->{
            softAssertions.assertThat(productDetailsPage.writeYourReviewHeader.getText())
                    .as("Check header text")
                    .isEqualTo("WRITE YOUR REVIEW");
        });
        productDetailsPage
                .inputQuantity("4")
                .clickAddToCartBtn();
                var cartPage = productDetailsPage.clickViewCartBtn();
        step("verify that product is displayed in cart page with exact quantity",()->{
            softAssertions.assertThat(cartPage.quantityThatShowedInCart.getText())
                    .as("Verify that product is displayed in cart page with exact quantity")
                    .isEqualTo("4");
        });
        softAssertions.assertAll();
    }
    @Test
    @DisplayName("Test case 17: Remove products from cart")
    @Owner("Aziz")
    @Tag("Test_Case_17")
    public void removeProductsFromCart(){

        SoftAssertions softAssertions = new SoftAssertions();

        var cartPage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickProductByName("Blue Top")
                .clickContinueShoppintBth()
                .clickProductByName("Men Tshirt")
                .clickViewCartBtn();
        step("Verify that cart page is displayed",()->{
            softAssertions.assertThat(cartPage.shoppintCartHeader.getText())
                    .as("Check Header text")
                    .isEqualTo("Shopping Cart");
        });
        cartPage
                .deleteProductFromCartByName("Blue Top")
                .deleteProductFromCartByName("Men Tshirt");
        step("ver",()->{
            softAssertions.assertThat(cartPage.cartTable.getText())
                    .as("Check that deleted products are not in the cart")
                    .doesNotContain("Blue Top","Men Tshirt");
        });
    }
}
