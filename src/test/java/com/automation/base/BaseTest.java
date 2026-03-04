package com.automation.base;

import com.automation.factory.PlaywrightFactory;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected PlaywrightFactory playwrightFactory;
    protected Page page;
    protected BrowserContext context;

    @BeforeMethod
    public void setUp() {
        playwrightFactory = new PlaywrightFactory();
        page = playwrightFactory.initBrowser();
        context = playwrightFactory.getContext();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (playwrightFactory != null) {
            playwrightFactory.tearDown();
        }
    }
}
