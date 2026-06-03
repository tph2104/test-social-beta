package com.auto.helpers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;

public class WaitHelper {
    private WebDriver driver;
    private static final int DEFAULT_TIMEOUT = 10;
    private static final int DEFAULT_POLLING = 2;

    public WaitHelper(WebDriver driver) {
        this.driver = driver;
    }

    public WebDriverWait getWebDriverWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public WebDriverWait getWebDriverWait(int timeoutInSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    public FluentWait<WebDriver> getFluentWait() {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(DEFAULT_TIMEOUT))
                .pollingEvery(Duration.ofSeconds(DEFAULT_POLLING))
                .ignoring(NoSuchElementException.class);
    }

    public FluentWait<WebDriver> getFluentWait(int timeoutInSeconds, int pollingInSeconds) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(Duration.ofSeconds(pollingInSeconds))
                .ignoring(NoSuchElementException.class);
    }

    public void waitForElementToBeVisible(WebElement element) {
        getWebDriverWait().until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementToBeVisible(By element) {
        getWebDriverWait().until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public void waitForElementToBeVisible(WebElement element, int timeoutInSeconds) {
        getWebDriverWait(timeoutInSeconds).until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementToBeVisible(By element, int timeoutInSeconds) {
        getWebDriverWait(timeoutInSeconds).until(ExpectedConditions.visibilityOfElementLocated(element));
    }

    public void waitForElementToBeClickable(WebElement element) {
        getWebDriverWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementToBeClickable(WebElement element, int timeoutInSeconds) {
        getWebDriverWait(timeoutInSeconds).until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementToBeInvisible(WebElement element) {
        getWebDriverWait().until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForElementToBeInvisible(WebElement element, int timeoutInSeconds) {
        getWebDriverWait(timeoutInSeconds).until(ExpectedConditions.invisibilityOf(element));
    }

    public void waitForPageToLoad() {
        getWebDriverWait().until(
                driver -> ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return document.readyState").equals("complete")
        );
    }
}
