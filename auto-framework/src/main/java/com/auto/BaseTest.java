package com.auto;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;

public class BaseTest {
    protected WebDriver driver;

    @BeforeTest
    public void beforeTest() throws MalformedURLException {
        driver = DriverFactory.getDriver();
    }

    @AfterTest
    public void afterTest() {
        if (driver != null) driver.quit();
        System.out.println("Test finished");
    }

    @BeforeClass
    public void beforeClass() throws MalformedURLException {
        driver = DriverFactory.getDriver();
    }

    @AfterClass
    public void afterClass() {
        if (driver != null) driver.quit();
    }

    @BeforeMethod
    public void beforeMethod() {
        String url = ConfigManager.get("base.url");
        driver.get(url);
    }

    /**
     * Capture screenshot + page source on test failure.
     * Runs inside TestNG's lifecycle so Allure test context is still open
     * and attachments bind correctly to the failed test case.
     */
    @AfterMethod(alwaysRun = true)
    public void captureOnFailure(ITestResult result) {
        if (result.getStatus() != ITestResult.FAILURE) return;
        try {
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment(
                        "Screenshot — " + result.getName(),
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png");
                Allure.addAttachment(
                        "Page Source — " + result.getName(),
                        "text/html",
                        driver.getPageSource(),
                        ".html");
                Allure.addAttachment(
                        "URL",
                        "text/plain",
                        driver.getCurrentUrl());
            }
        } catch (Exception e) {
            System.err.println("[BaseTest] Failed to capture failure artifacts: " + e.getMessage());
        }
    }
}
