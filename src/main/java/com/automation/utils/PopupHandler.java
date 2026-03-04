package com.automation.utils;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class PopupHandler {

    public static void dismissPopups(Page page) {
        double shortTimeout = ConfigReader.getDouble("popup.dismiss.timeout");

        // XPath selectors for common Amazon popups
        tryClickIfVisible(page, "xpath=//input[@data-action-type='DISMISS']", shortTimeout);
        tryClickIfVisible(page, "xpath=//*[@data-action='a-popover-close']", shortTimeout);
        tryClickIfVisible(page, "xpath=//button[@id='sp-cc-accept']", shortTimeout);
    }

    private static void tryClickIfVisible(Page page, String selector, double timeout) {
        try {
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(timeout));
            page.locator(selector).click();
        } catch (Exception e) {
            // Popup not present - expected behavior
        }
    }
}
