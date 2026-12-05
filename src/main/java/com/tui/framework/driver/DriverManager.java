package com.tui.framework.driver;
import io.appium.java_client.AppiumDriver;
public final class DriverManager {
    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();
    private DriverManager() {}
    public static AppiumDriver getDriver() {
        if (DRIVER.get() == null) throw new IllegalStateException("Driver is not initialized for this thread");
        return DRIVER.get();
    }
    public static void setDriver(AppiumDriver driver) { DRIVER.set(driver); }
    public static void quitDriver() {
        AppiumDriver driver = DRIVER.get();
        try { if (driver != null) driver.quit(); } finally { DRIVER.remove(); }
    }
}
