package com.auto.helpers;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ElementHelper {
    private WebDriver driver;
    private WaitHelper waitHelper;

    public ElementHelper(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
    }

    public WebElement findElement(By locator) {
        try {
            return driver.findElement(locator);
        } catch (NoSuchElementException e) {
            throw new NoSuchElementException("Element not found with locator: " + locator, e);
        }
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public void click(By locator) {
        try {
            WebElement element = findElement(locator);
            waitHelper.waitForElementToBeClickable(element);
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click element: " + locator, e);
        }
    }

    public void click(WebElement element) {
        try {
            waitHelper.waitForElementToBeClickable(element);
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click element", e);
        }
    }

    public void sendKeys(By locator, String text) {
        try {
            WebElement element = findElement(locator);
            waitHelper.waitForElementToBeVisible(element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send keys to element: " + locator, e);
        }
    }

    public void sendKeys(WebElement element, String text) {
        try {
            waitHelper.waitForElementToBeVisible(element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send keys to element", e);
        }
    }

    public String getText(By locator) {
        WebElement element = findElement(locator);
        waitHelper.waitForElementToBeVisible(element);
        return element.getText();
    }

    public String getText(WebElement element) {
        waitHelper.waitForElementToBeVisible(element);
        return element.getText();
    }

    public String getAttribute(By locator, String attributeName) {
        WebElement element = findElement(locator);
        return element.getAttribute(attributeName);
    }

    public String getAttribute(WebElement element, String attributeName) {
        return element.getAttribute(attributeName);
    }

    public boolean isDisplayed(By locator) {
        try {
            return findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        return findElement(locator).isEnabled();
    }

    public boolean isEnabled(WebElement element) {
        return element.isEnabled();
    }

    public boolean isSelected(By locator) {
        return findElement(locator).isSelected();
    }

    public boolean isSelected(WebElement element) {
        return element.isSelected();
    }

    public void selectByVisibleText(By locator, String text) {
        Select select = new Select(findElement(locator));
        select.selectByVisibleText(text);
    }

    public void selectByValue(By locator, String value) {
        Select select = new Select(findElement(locator));
        select.selectByValue(value);
    }

    public void selectByIndex(By locator, int index) {
        Select select = new Select(findElement(locator));
        select.selectByIndex(index);
    }

    public void waitForElement(By locator) {
        WebElement element = findElement(locator);
        waitHelper.waitForElementToBeVisible(element);
    }

    public void waitForElement(WebElement element) {
        waitHelper.waitForElementToBeVisible(element);
    }

    public void waitForElementClickable(By locator) {
        WebElement element = findElement(locator);
        waitHelper.waitForElementToBeClickable(element);
    }

    public void waitForElementClickable(WebElement element) {
        waitHelper.waitForElementToBeClickable(element);
    }

    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToElement(By locator) {
        WebElement element = findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void clickWithJavaScript(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public void clickWithJavaScript(By locator) {
        WebElement element = findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
}
