package com.tui.framework.utils;

import com.tui.framework.driver.DriverManager;

public final class PlatformUtils {

    private PlatformUtils() {
    }

    public static boolean isAndroid() {
        String platform = DriverManager.getDriver()
                .getCapabilities()
                .getPlatformName()
                .toString();

        return platform.equalsIgnoreCase("android");
    }

    public static boolean isIOS() {
        String platform = DriverManager.getDriver()
                .getCapabilities()
                .getPlatformName()
                .toString();

        return platform.equalsIgnoreCase("ios");
    }
}