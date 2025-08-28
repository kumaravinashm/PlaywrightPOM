package com.qa.app.pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private final Page page;

    public HomePage(Page page) {
        this.page = page; // just assign, no browser creation here
    }

    public String getHomePageTitle() {
        return page.title();
    }
}
