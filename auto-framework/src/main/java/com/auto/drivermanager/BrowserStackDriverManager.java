package com.auto.drivermanager;

import com.auto.ConfigManager;
import com.auto.driverOptions.BrowserStackOptionsConfig;
import com.auto.driverOptions.ChromeOptionsConfig;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class BrowserStackDriverManager {

    public WebDriver getDriver() throws MalformedURLException {
        Map<String, String> configs = ConfigManager.getConfigs();
        Map<String, Object> bstackOptions = BrowserStackOptionsConfig.getBSOptions();

        MutableCapabilities capabilities = new MutableCapabilities();
        String browserName = configs.get("auto.browser");
        capabilities.setCapability("browserName", browserName);

        if (browserName.equalsIgnoreCase("chrome")) {
            capabilities.setCapability(ChromeOptions.CAPABILITY, ChromeOptionsConfig.getOptions());
        } // add more browser options here: Firefox, Safari, Edge
        capabilities.setCapability("bstack:options", bstackOptions);

        String username = configs.get("auto.username");
        String accessKey = configs.get("auto.accessKey");

        String formatUrl = String.format("https://%s:%s@hub-cloud.browserstack.com/wd/hub", username, accessKey);
        URL url = new URL(formatUrl);
        return new RemoteWebDriver(url, capabilities);
    }
}
