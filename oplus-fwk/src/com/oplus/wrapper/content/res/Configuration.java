package com.oplus.wrapper.content.res;

import com.oplus.wrapper.app.WindowConfiguration;

public class Configuration {
    private final android.content.res.Configuration mConfiguration;

    public Configuration(android.content.res.Configuration configuration) {
        this.mConfiguration = configuration;
    }

    public static boolean getUserSetLocale(android.content.res.Configuration configuration) {
        return configuration.userSetLocale;
    }

    public static WindowConfiguration getWindowConfiguration(
            android.content.res.Configuration configuration) {
        return new WindowConfiguration(configuration.windowConfiguration);
    }

    public static void setUserSetLocale(
            android.content.res.Configuration configuration, boolean userSetLocale) {
        configuration.userSetLocale = userSetLocale;
    }

    public boolean getUserSetLocale() {
        return this.mConfiguration.userSetLocale;
    }

    public WindowConfiguration getWindowConfiguration() {
        return new WindowConfiguration(this.mConfiguration.windowConfiguration);
    }

    public void setUserSetLocale(boolean userSetLocale) {
        this.mConfiguration.userSetLocale = userSetLocale;
    }
}
