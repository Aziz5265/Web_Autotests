package com.gucci.config;

import org.aeonbits.owner.ConfigCache;

public class ConfigurationManager {

    public static IAppConfig getAppConfig(){
        return ConfigCache.getOrCreate(IAppConfig.class);
    }
}
