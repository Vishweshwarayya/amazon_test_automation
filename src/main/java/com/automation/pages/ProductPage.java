package com.automation.pages;

import com.automation.utils.PopupHandler;
import com.automation.utils.WaitHelper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductPage {

    private final Page page;

    // --- XPath Locators ---
    private Locator productTitle() {
        return page.locator("xpath=//span[@id='productTitle']");
    }

    private Locator quantityDropdown() {
        return page.locator("xpath=//select[@id='quantity']");
    }

    private Locator addToCartButton() {
        return page.locator("xpath=//input[@id='add-to-cart-button']");
    }

    private Locator cartSubtotalSection() {
        return page.locator("xpath=//*[@id='sw-subtotal'] | //*[@id='sc-subtotal-label-activecart'] | //*[@id='huc-v2-order-row-container']");
    }

    private Locator cartSubtotalPrice() {
        // Price is an h2 sibling of #sw-subtotal, not a child
        return page.locator("xpath=//h2[contains(@class,'a-color-price')] | //*[contains(@class,'a-color-price')]");
    }

    public ProductPage(Page page) {
        this.page = page;
    }

    public String getProductTitle() {
        productTitle().waitFor();
        return productTitle().textContent().trim();
    }

    public boolean isProductPageDisplayed() {
        try {
            productTitle().waitFor();
            return productTitle().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public ProductPage selectQuantity(int quantity) {
        String quantityStr = String.valueOf(quantity);
        try {
            quantityDropdown().selectOption(quantityStr);
        } catch (Exception e) {
            // Fallback for custom dropdown
            quantityDropdown().click();
            page.locator("xpath=//select[@id='quantity']/option[@value='" + quantityStr + "']"
                    + " | //li//a[text()='" + quantityStr + "']").click();
        }
        return this;
    }

    public ProductPage addToCart() {
        addToCartButton().click();
        WaitHelper.waitForPageLoad(page);
        PopupHandler.dismissPopups(page);
        return this;
    }

    public boolean isCartSubtotalDisplayed() {
        try {
            cartSubtotalSection().first().waitFor();
            return cartSubtotalSection().first().isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCartSubtotalPrice() {
        return cartSubtotalPrice().first().textContent().trim();
    }

    private Locator goToCartButton() {
        // "Go to Cart" button on the add-to-cart confirmation page
        return page.locator("xpath=//a[@id='hlb-view-cart'] | //a[@data-csa-c-slot-id='sw-gtc'] | //span[text()='Go to Cart']/ancestor::a[1]");
    }

    public CartPage goToCart() {
        goToCartButton().first().click();
        WaitHelper.waitForPageLoad(page);
        return new CartPage(page);
    }
}
