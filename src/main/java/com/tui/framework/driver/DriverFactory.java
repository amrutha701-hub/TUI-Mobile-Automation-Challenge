package com.tui.framework.driver;

import com.tui.framework.config.ConfigManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.MutableCapabilities;

import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static AppiumDriver createDriver() {
        String platform = ConfigManager.get("platform").toLowerCase();
        String execution = ConfigManager.get("execution").toLowerCase();
        try {
            if ("cloud".equals(execution)) return createCloudDriver(platform);
            URI server = URI.create(ConfigManager.required("appium.server.url"));
            if ("ios".equals(platform)) {
                XCUITestOptions options = new XCUITestOptions().setDeviceName(ConfigManager.required("device.name")).setAutomationName("XCUITest").setApp(ConfigManager.required("app.path")).setNewCommandTimeout(Duration.ofSeconds(120));
                String version = ConfigManager.get("platform.version");
                if (!version.isBlank()) options.setPlatformVersion(version);
                return new IOSDriver(server.toURL(), options);
            }
            UiAutomator2Options options = new UiAutomator2Options().setDeviceName(ConfigManager.required("device.name")).setAutomationName("UiAutomator2").setApp(ConfigManager.required("app.path")).setAutoGrantPermissions(true).setNoReset(ConfigManager.bool("no.reset")).setNewCommandTimeout(Duration.ofSeconds(120));
            String udid = ConfigManager.get("device.udid");
            if (!udid.isBlank()) options.setUdid(udid);
            return new AndroidDriver(server.toURL(), options);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to create Appium session", e);
        }
    }

    private static AppiumDriver createCloudDriver(String platform) throws Exception {
        MutableCapabilities options = "ios".equals(platform) ? new XCUITestOptions() : new UiAutomator2Options();
        options.setCapability("appium:deviceName", ConfigManager.required("cloud.device.name"));
        options.setCapability("appium:app", ConfigManager.required("cloud.app.id"));
        String version = ConfigManager.get("platform.version");
        if (!version.isBlank()) options.setCapability("appium:platformVersion", version);
        Map<String, Object> provider = new HashMap<>();
        provider.put("userName", ConfigManager.required("cloud.username"));
        provider.put("accessKey", ConfigManager.required("cloud.access.key"));
        provider.put("projectName", "TUI Mobile Challenge");
        provider.put("buildName", System.getProperty("build.name", "local-build"));
        provider.put("sessionName", System.getProperty("session.name", "TUI Cucumber scenario"));
        options.setCapability(ConfigManager.get("cloud.options.prefix"), provider);
        return new AppiumDriver(URI.create(ConfigManager.required("cloud.server.url")).toURL(), options);
    }
}
