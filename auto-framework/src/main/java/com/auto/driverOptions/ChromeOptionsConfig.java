package com.auto.driverOptions;

import com.auto.ConfigManager;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

public class ChromeOptionsConfig {

    public static ChromeOptions getOptions() {
        Map<String, String> configs = ConfigManager.getConfigs();
        ChromeOptions options = new ChromeOptions();
        // filter configs to get only chrome options
        String prefix = "chrome.";
        for (String key : configs.keySet()) {
            if (key.startsWith(prefix)) {
                String value = configs.get(key);
                String newKey = key.replace(prefix, "");

                String argument = "";
                if (value != null && !value.isEmpty()) {
                    // chrome.start-maximized=true
                    argument = "--" + newKey + "=" + value; // --start-maximized=true
                } else{
                    // incognito mode: --incognito
                    argument = "--" + newKey;
                }

                System.out.println(argument);
                options.addArguments(argument);
            }
        }
        return options;
    }
}
