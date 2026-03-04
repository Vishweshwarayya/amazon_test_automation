package com.automation.factory;

import com.automation.config.ConfigReader;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    public Page initBrowser() {
        String browserType = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        int slowMotion = ConfigReader.getInt("slowMotion");

        playwright = Playwright.create();

        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(slowMotion)
                .setArgs(java.util.Arrays.asList("--start-maximized"));

        switch (browserType) {
            case "firefox":
                browser = playwright.firefox().launch(launchOptions);
                break;
            case "webkit":
                browser = playwright.webkit().launch(launchOptions);
                break;
            case "chromium":
            default:
                browser = playwright.chromium().launch(launchOptions);
                break;
        }

        // No viewport size = browser uses full maximized window size
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(null));

        context.setDefaultTimeout(ConfigReader.getDouble("default.timeout"));
        context.setDefaultNavigationTimeout(ConfigReader.getDouble("navigation.timeout"));

        page = context.newPage();
        return page;
    }

    public BrowserContext getContext() {
        return context;
    }

    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
