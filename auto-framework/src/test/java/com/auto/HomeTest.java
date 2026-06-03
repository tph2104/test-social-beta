package com.auto;

import com.auto.listeners.TestListener;
import com.auto.pages.HomePage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;

@Epic("Selenium.dev Homepage")
@Feature("Landing page")
@Listeners(TestListener.class)
public class HomeTest extends BaseTest {

    @Test
    @Description("Verify the homepage H1 header text")
    @Severity(NORMAL)
    @Story("Header verification")
    public void testHeaderText() {
        HomePage homePage = new HomePage(driver);
        String headerText = homePage.getTitle();
        Assert.assertEquals(headerText, "Selenium automates browsers. That's it!");
    }

    @Test
    @Description("Verify the homepage logo is displayed")
    @Severity(CRITICAL)
    @Story("Header verification")
    public void testLogoDisplayed() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be displayed on homepage");
    }

}
