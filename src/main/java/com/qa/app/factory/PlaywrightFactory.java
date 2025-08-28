package com.qa.app.factory;

import com.microsoft.playwright.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PlaywrightFactory {

    private static final Logger log = LoggerFactory.getLogger(PlaywrightFactory.class);

    private Playwright playwright;
    private Browser browser;
    private BrowserContext browserContext;
    private Page page;
    private boolean initialized = false;

    public PlaywrightFactory() {
        System.out.println("PlaywrightFactory constructor called");
        Thread.dumpStack();
    }

    public synchronized Page initBrowser(String browserType, boolean headless) {
        System.out.println("initBrowser called");
        Thread.dumpStack();

        if (initialized) {
            log.info("Reusing existing browser instance");
            return page;
        }

        log.info(String.format("Initializing browser: %s, headless=%s", browserType, headless));
        playwright = Playwright.create();
        switch (browserType.toLowerCase()) {
            case "chromium":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                break;
            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                break;
            case "webkit":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless));
                break;
            case "chrome":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setChannel("chrome").setHeadless(headless));
                break;
            case "edge":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setChannel("msedge").setHeadless(headless));
                break;
            case "safari":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions()
                        .setChannel("safari").setHeadless(headless));
                break;
            default:
                log.error("Unsupported browser type: " + browserType);
                throw new RuntimeException("Unsupported browser type");
        }
        browserContext = browser.newContext();
        page = browserContext.newPage();
        page.navigate("https://opensource-demo.orangehrmlive.com/");

        initialized = true;
        log.info("Browser initialized successfully");
        return page;
    }

    public synchronized void closeBrowser() {
        log.info("Closing browser...");
        if (!initialized) {
            log.info("Browser not initialized, nothing to close.");
            return;
        }
        if (page != null && !page.isClosed()) page.close();
        if (browserContext != null) browserContext.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        initialized = false;
        log.info("Browser closed");
    }
}
