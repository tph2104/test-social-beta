package com.auto.drivermanager;

import com.auto.driverOptions.ChromeOptionsConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

public class ChromeDriverManager {
    public WebDriver getDriver() {
        // create options from configs
        ChromeOptions options = ChromeOptionsConfig.getOptions();

        // create driver
        return new ChromeDriver(options);
    }
}
