package com.automation.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

public class WaitHelper {

    public static void waitForVisible(Page page, String selector, double timeout) {
        page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(timeout));
    }

    public static void waitForPageLoad(Page page) {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }

    public static void waitForUrlContains(Page page, String urlSubstring, double timeout) {
        page.waitForURL("**/*" + urlSubstring + "*",
                new Page.WaitForURLOptions().setTimeout(timeout));
    }
}
