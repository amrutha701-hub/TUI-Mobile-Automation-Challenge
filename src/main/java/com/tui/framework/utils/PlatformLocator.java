package com.tui.framework.utils;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import java.io.InputStream;
import java.util.Properties;

public final class PlatformLocator {

    private static final Properties IOS_LOCATORS = new Properties();

    static {
        try (InputStream input =
                PlatformLocator.class.getClassLoader()
                    .getResourceAsStream(
                        "config/ios-locators.properties"
                    )) {

            if (input == null) {
                throw new IllegalStateException(
                    "iOS locator configuration file not found"
                );
            }

            IOS_LOCATORS.load(input);

        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private PlatformLocator() {
    }

    public static By get(
            String androidId,
            String iosAccessibilityId) {

        if (PlatformUtils.isAndroid()) {

            return AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\""
                + androidId + "\")"
            );

        } else if (PlatformUtils.isIOS()) {

            String iosId = iosAccessibilityId;

            // If no iOS identifier was supplied,
            // read it from the configuration file.
            if (iosId == null || iosId.isBlank()) {
                iosId = IOS_LOCATORS.getProperty(
                    androidId, ""
                ).trim();
            }

            if (iosId.isBlank()) {
                throw new IllegalStateException(
                    "Missing iOS accessibility identifier for: "
                    + androidId
                    + ". Configure it in ios-locators.properties"
                );
            }

            return AppiumBy.accessibilityId(iosId);

        } else {
            throw new IllegalStateException(
                "Unsupported mobile platform"
            );
        }
    }
}