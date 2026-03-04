package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage {

    private final Page page;

    // --- XPath Locators ---
    private Locator shoppingCartHeading() {
        return page.locator("xpath=//h1[contains(text(),'Shopping Cart')] | //h2[contains(text(),'Shopping Cart')]");
    }

    private Locator activeCart() {
        return page.locator("xpath=//*[@id='sc-active-cart'] | //*[contains(@class,'sc-list-body')]");
    }

    private Locator cartItemTitle() {
        return page.locator("xpath=//*[contains(@class,'sc-list-item')]//*[contains(@class,'sc-product-title')]");
    }

    public CartPage(Page page) {
        this.page = page;
    }

    public boolean isShoppingCartDisplayed() {
        try {
            activeCart().first().waitFor();
            return shoppingCartHeading().first().isVisible()
                    || activeCart().first().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstCartItemName() {
        cartItemTitle().first().waitFor();
        return cartItemTitle().first().textContent().trim();
    }

    public String getFirstCartItemQuantity() {
        // The quantity input is hidden (Amazon uses a custom dropdown).
        // Use JS to read the value directly from the hidden input.
        Object value = page.evaluate(
                "() => {"
                + "  const input = document.querySelector('.sc-quantity-textfield, input[name=\"quantityBox\"]');"
                + "  return input ? input.value : null;"
                + "}");
        return value != null ? value.toString() : "";
    }
}
