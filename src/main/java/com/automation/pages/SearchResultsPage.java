package com.automation.pages;

import com.automation.utils.PopupHandler;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class SearchResultsPage {

    private final Page page;

    // --- XPath Locators ---
    private Locator searchResults() {
        return page.locator("xpath=//*[@data-component-type='s-search-result']");
    }

    public SearchResultsPage(Page page) {
        this.page = page;
    }

    public int getResultCount() {
        searchResults().first().waitFor();
        return searchResults().count();
    }

    public boolean hasResults() {
        return getResultCount() > 0;
    }

    /**
     * Select a product by partial name match.
     * Clicks the product link directly. Skips sponsored results
     * (which use /sspa/click? instead of /dp/).
     * Amazon opens products in a new tab - captured via context.waitForPage().
     */
    public ProductPage selectProduct(String productNameSubstring) {
        searchResults().first().waitFor();

        // Find the matching non-sponsored product and click its link
        int count = searchResults().count();
        Locator targetLink = null;

        for (int i = 0; i < count; i++) {
            Locator result = searchResults().nth(i);
            String text = result.textContent();
            if (text.contains(productNameSubstring)) {
                // Only select non-sponsored results (have /dp/ links, not /sspa/click?)
                Locator dpLink = result.locator("xpath=.//a[contains(@href, '/dp/')]");
                if (dpLink.count() > 0) {
                    targetLink = dpLink.first();
                    break;
                }
            }
        }

        if (targetLink == null) {
            throw new RuntimeException("Product '" + productNameSubstring + "' not found in search results");
        }

        // Remove target="_blank" so the link opens in the same tab
        targetLink.evaluate("el => el.removeAttribute('target')");
        targetLink.click();
        page.waitForLoadState();
        PopupHandler.dismissPopups(page);

        return new ProductPage(page);
    }
}
