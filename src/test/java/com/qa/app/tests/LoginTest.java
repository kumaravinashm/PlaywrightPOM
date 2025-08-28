package com.qa.app.tests;

import com.microsoft.playwright.Page;
import com.qa.app.PlaywrightPOMApplication;
import com.qa.app.factory.PlaywrightFactory;
import com.qa.app.pages.HomePage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.*;

@SpringBootTest(classes = PlaywrightPOMApplication.class)
public class LoginTest extends AbstractTestNGSpringContextTests {

@Autowired
    private PlaywrightFactory playwrightFactory;

    private HomePage homePage;
    private Page page;

    @BeforeClass
    public void setup() {
        page = playwrightFactory.initBrowser("chromium", false); // browser launches here
        homePage = new HomePage(page);
    }

    @Test
    public void testHomePageTitle() {
        String title = homePage.getHomePageTitle();
        Assert.assertEquals(title, "OrangeHRM");
    }

    @AfterClass
    public void tearDown() {
        playwrightFactory.closeBrowser();
    }
}
