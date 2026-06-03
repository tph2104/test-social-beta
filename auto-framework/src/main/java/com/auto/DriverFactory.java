package com.auto;

import com.auto.drivermanager.BrowserStackDriverManager;
import com.auto.drivermanager.ChromeDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.MalformedURLException;
import java.util.Map;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            Map<String, String> configs = ConfigManager.getConfigs();
            String browser = configs.get("auto.browser");
            String remote = configs.get("auto.remote");

            if (remote != null && remote.equalsIgnoreCase("browserstack")) {
                BrowserStackDriverManager browserStackDriverManager = new BrowserStackDriverManager();
                driver = browserStackDriverManager.getDriver();
            } else {
                if (browser == null || browser.equalsIgnoreCase("chrome")) {
                    ChromeDriverManager chromeDriverManager = new ChromeDriverManager();
                    driver = chromeDriverManager.getDriver();
                } else if (browser.equalsIgnoreCase("firefox")) {
                    driver = new FirefoxDriver();
                    // FirefoxDriverManager chromeDriverManager = new FirefoxDriverManager();
                } else if (browser.equalsIgnoreCase("safari")) {
                    driver = new SafariDriver();
                    // SafariDriverManager chromeDriverManager = new SafariDriverManager();
                } else if (browser.equalsIgnoreCase("edge")) {
                    driver = new EdgeDriver();
                    // EdgeDriverManager chromeDriverManager = new EdgeDriverManager();
                } else {
                    throw new RuntimeException("Browser " + browser + " not supported");
                }
            }
        }
        return driver;
    }
}
