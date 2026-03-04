package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.testdata.TestData;
import com.automation.testdata.TestDataProvider;
import com.automation.pages.CartPage;
import com.automation.pages.HomePage;
import com.automation.pages.ProductPage;
import com.automation.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @DataProvider(name = "productData")
    public Object[][] productData() {
        return TestDataProvider.loadAsDataProvider(
                "testdata/smart_tank_589.json"
                // Add more JSON files here to run the same test with different data:
                // , "testdata/smart_tank_529.json"
        );
    }

    @Test(dataProvider = "productData",
          description = "Verify end-to-end flow: search product, add to cart with quantity, verify cart contents")
    public void testSearchAndAddToCart(TestData data) {

        // Step 1: Navigate to Amazon.in
        HomePage homePage = new HomePage(page);
        homePage.navigateTo();

        // Step 2: Search for product
        SearchResultsPage searchResultsPage = homePage.searchFor(data.getSearchTerm());

        // Step 3: Verify search produces results
        Assert.assertTrue(searchResultsPage.hasResults(),
                "Search should return results for: " + data.getSearchTerm());
        int resultCount = searchResultsPage.getResultCount();
        Assert.assertTrue(resultCount >= data.getMinSearchResultCount(),
                "Expected at least " + data.getMinSearchResultCount()
                        + " results, but found: " + resultCount);

        // Step 4: Select the printer with matching name
        ProductPage productPage = searchResultsPage.selectProduct(
                data.getProductNameContains());

        // Step 5: Verify Product page opens
        Assert.assertTrue(productPage.isProductPageDisplayed(),
                "Product page should be displayed");
        String actualTitle = productPage.getProductTitle();
        Assert.assertTrue(actualTitle.contains(data.getProductNameContains()),
                "Product title should contain '" + data.getProductNameContains()
                        + "' but was: " + actualTitle);

        // Step 6: Select Quantity
        productPage.selectQuantity(data.getQuantity());

        // Step 7: Click "Add to Cart"
        productPage.addToCart();

        // Step 8: Verify Cart Subtotal appears and verify the price
        Assert.assertTrue(productPage.isCartSubtotalDisplayed(),
                "Cart subtotal should be visible after adding to cart");
        String subtotalPrice = productPage.getCartSubtotalPrice();
        Assert.assertNotNull(subtotalPrice, "Subtotal price should not be null");
        Assert.assertFalse(subtotalPrice.isEmpty(), "Subtotal price should not be empty");

        // Step 9: Click "Go to Cart"
        CartPage cartPage = productPage.goToCart();

        // Step 10: Verify Shopping Cart opens
        Assert.assertTrue(cartPage.isShoppingCartDisplayed(),
                "Shopping cart page should be displayed");

        // Step 11: Verify items in cart (item name and quantity)
        String cartItemName = cartPage.getFirstCartItemName();
        Assert.assertTrue(cartItemName.contains(data.getCartItemNameContains()),
                "Cart item name should contain '" + data.getCartItemNameContains()
                        + "' but was: " + cartItemName);

        String cartItemQty = cartPage.getFirstCartItemQuantity();
        Assert.assertEquals(cartItemQty, String.valueOf(data.getExpectedCartQuantity()),
                "Cart item quantity should be " + data.getExpectedCartQuantity());
    }
}
