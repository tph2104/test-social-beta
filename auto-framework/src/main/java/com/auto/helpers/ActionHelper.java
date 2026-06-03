package com.auto.helpers;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionHelper {
    private WebDriver driver;
    private Actions actions;

    public ActionHelper(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public void moveToElement(WebElement element) {
        actions.moveToElement(element).perform();
    }

    public void clickAndHold(WebElement element) {
        actions.clickAndHold(element).perform();
    }

    public void release(WebElement element) {
        actions.release(element).perform();
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public void contextClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

    public void dragAndDropBy(WebElement source, int xOffset, int yOffset) {
        actions.dragAndDropBy(source, xOffset, yOffset).perform();
    }

    public void moveByOffset(int xOffset, int yOffset) {
        actions.moveByOffset(xOffset, yOffset).perform();
    }

    public void keyDown(Keys key) {
        actions.keyDown(key).perform();
    }

    public void keyUp(Keys key) {
        actions.keyUp(key).perform();
    }

    public void sendKeys(CharSequence... keys) {
        actions.sendKeys(keys).perform();
    }

    public void sendKeys(WebElement element, CharSequence... keys) {
        actions.sendKeys(element, keys).perform();
    }

    public void clickAndHoldThenRelease(WebElement element) {
        actions.clickAndHold(element).release().perform();
    }

    public void hoverAndClick(WebElement hoverElement, WebElement clickElement) {
        actions.moveToElement(hoverElement)
                .pause(500)
                .click(clickElement)
                .perform();
    }

    public void scrollToElement(WebElement element) {
        actions.scrollToElement(element).perform();
    }

    public void scrollByAmount(int deltaX, int deltaY) {
        actions.scrollByAmount(deltaX, deltaY).perform();
    }
}
