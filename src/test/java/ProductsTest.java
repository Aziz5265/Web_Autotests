import com.gucci.entities.UserGenerated;
import com.gucci.layers.web.page.home.HomePage;
import com.gucci.layers.web.page.sections.ProductPage;
import io.qameta.allure.Owner;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.gucci.data.Sections.PRODUCT;
import static io.qameta.allure.Allure.step;

public class ProductsTest extends BaseWebTest {
    @Test
    @DisplayName("Test Case 12: Add products in cart by name")
    @Owner("Aziz")
    @Tag("Test_Case_12")
    public void addProductsInCartByName() {

        var prodName = "Sleeveless Dress";
        var prodName2 = "Winter Top";
        List<String> expectedQuantity = List.of("1", "1");

        SoftAssertions softAssertions = new SoftAssertions();

        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .switchBetweenSection(PRODUCT, ProductPage.class)
                .waitForPageLoaded();
        String expectedPrice1 = productPage.getPriceOfProduct(prodName);
        String expectedPrice2 = productPage.getPriceOfProduct(prodName2);
        var cartPage = productPage.addToCartByName(prodName)
                .clickContinueShoppingBtn()
                .addToCartByName(prodName2)
                .clickViewCartBtn();
        step("Verify both products are added to cart", () -> {
            List<String> expectedProducts = List.of(prodName, prodName2);
            softAssertions.assertThat(expectedProducts)
                    .as("")
                    .containsExactlyInAnyOrderElementsOf(cartPage.getAllProductNamesInCart());
        });
        step("verify their prices", () -> {
            List<String> expectedPrices = List.of(expectedPrice1, expectedPrice2);
            softAssertions.assertThat(expectedPrices)
                    .as("")
                    .containsExactlyInAnyOrderElementsOf(cartPage.getAllProductPricesInCart());
        });
        step("verify their quantity", () -> {
            softAssertions.assertThat(cartPage.getAllProductQuantitiesInCart())
                    .as("Check product quantities in cart")
                    .containsExactlyInAnyOrderElementsOf(expectedQuantity);
        });
        step("verify their total prices", () -> {
            List<String> expectedTotals = List.of(productPage.getPriceOfProduct(prodName), productPage.getPriceOfProduct(prodName2));
            softAssertions.assertThat(cartPage.getAllProductTotalPricesInCart())
                    .as("Check product total prices in cart")
                    .containsExactlyInAnyOrderElementsOf(expectedTotals);
        });
        softAssertions.assertAll();
    }

    @Test
    @DisplayName("Test case 19: View cart brand products")
    @Owner("Aziz")
    @Tag("Test_Case_19")
    public void viewBrandProductsTest() {

        SoftAssertions softAssertions = new SoftAssertions();

        String brand = "Madame";
        String brand2 = "Kookie Kids";

        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickProductBtn();
        step("Verify that Brands are visible on left side bar", () -> {
            softAssertions.assertThat(productPage.brandsTable.getText())
                    .as("check text")
                    .contains("Madame", "Polo", "H&M", "Mast & Harbour");
        });
        productPage.clickToBrandByName(brand);
        step("Verify that user is navigated to brand page", () -> {
            softAssertions.assertThat(productPage.brandProductsHeader.getText())
                    .as("Check header")
                    .contains(brand);
        });
        productPage.clickToBrandByName(brand2);
        step("Verify that user is navigated to that brand page", () -> {
            softAssertions.assertThat(productPage.brandProductsHeader.getText())
                    .as("Check header")
                    .contains(brand2);
        });

    }

    @Test
    @DisplayName("Test case 20: search products and verify cart after login")
    public void searchProductsAndVerifyCart() {

        SoftAssertions softAssertions = new SoftAssertions();
        String searchedWord = "men";

        var productPage = open("", HomePage.class)
                .waitForPageLoaded()
                .clickProductBtn();

        step("Verify user is navigated to ALL PRODUCTS page successfully", () -> {
            softAssertions.assertThat(productPage.allProductsHeader.getText())
                    .as("check header text")
                    .isEqualTo("ALL PRODUCTS");
        });

        productPage
                .inputProductNameInSearchField(searchedWord);

        step("Verify 'SEARCHED PRODUCTS' is visible", () -> {
            softAssertions.assertThat(productPage.searchedProductHeader.getText())
                    .as("Check header")
                    .isEqualTo("SEARCHED PRODUCTS");
        });

        List<String> validProductNames = new ArrayList<>();

        List<String> productNames = productPage.getAllSearchedProductsName();

        step("Verify all the products related to search are visible", () -> {
                    productNames.forEach(name -> {
                        softAssertions.assertThat(name.toLowerCase())
                                .as("Product contains searched word")
                                .contains(searchedWord.toLowerCase());
                        validProductNames.add(name);
                    });

                    productPage.addAllProductsToCart();
                });
            var cartPage = productPage.clickCartBtn();

            step("verify that products are visible in cart", () -> {
                List<String> cartProducts = cartPage.getAllProductNamesInCart();
                validProductNames.forEach(product ->
                        softAssertions.assertThat(cartProducts)
                                .as("Check that product '" + product + "' is in the cart")
                                .contains(product)
                );
            });

            cartPage.clickLoginBtn()
                    .loginUser("azizaziz@gmail.com", "123", HomePage.class)
                    .clickCartBtn();

            step("verify that products are visible in cart", () -> {
                List<String> cartProducts = cartPage.getAllProductNamesInCart();
                validProductNames.forEach(product ->
                        softAssertions.assertThat(cartProducts)
                                .as("Check that product '" + product + "' is in the cart")
                                .contains(product)
                );
            });
        softAssertions.assertAll();
    }
}
