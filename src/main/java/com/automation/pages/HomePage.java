package com.automation.pages;

import com.automation.config.ConfigReader;
import com.automation.utils.PopupHandler;
import com.automation.utils.WaitHelper;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {

    private final Page page;

    // --- XPath Locators ---
    private Locator searchBox() {
        return page.locator("xpath=//input[@id='twotabsearchtextbox']");
    }

    private Locator searchButton() {
        return page.locator("xpath=//input[@id='nav-search-submit-button']");
    }

    public HomePage(Page page) {
        this.page = page;
    }

    public HomePage navigateTo() {
        page.navigate(ConfigReader.get("base.url"));
        WaitHelper.waitForPageLoad(page);
        PopupHandler.dismissPopups(page);
        return this;
    }

    public SearchResultsPage searchFor(String searchTerm) {
        searchBox().fill(searchTerm);
        searchButton().click();
        WaitHelper.waitForPageLoad(page);
        return new SearchResultsPage(page);
    }
}
