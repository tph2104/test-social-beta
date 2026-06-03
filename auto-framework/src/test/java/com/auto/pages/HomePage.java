package com.auto.pages;

import com.auto.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    private By logo = By.xpath("//*[@class='navbar-brand']");

    @FindBy(xpath = "//body//main//h1")
    private WebElement title;

    @FindBy(xpath = "//div[@class='selenium-button-container']")
    private WebElement seleniumWebDriverReadMore;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return title.getText();
    }

    public void clickOnReadMoreSeleniumWebDriver() {
        elementHelper.click(seleniumWebDriverReadMore);
    }

    public boolean isLogoDisplayed() {
        return elementHelper.isDisplayed(logo);
    }
}
