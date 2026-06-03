package com.auto.driverOptions;

import com.auto.ConfigManager;

import java.util.HashMap;
import java.util.Map;

public class BrowserStackOptionsConfig {

    public static Map<String, Object> getBSOptions() {
        Map<String, String> configs = ConfigManager.getConfigs();
        Map<String, Object> bstackOptions = new HashMap<String, Object>();

        for (String key : configs.keySet()) {
            if (key.startsWith("bsstack.")) {
                String value = configs.get(key);
                String newKey = key.replace("bsstack.", "");
                bstackOptions.put(newKey, value);
            }
        }
        return bstackOptions;
    }
}
