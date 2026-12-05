package com.tui.framework.utils;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public final class PlatformLocator {

    private PlatformLocator() {
    }

    public static By get(String androidId, String iosAccessibilityId) {

        if (PlatformUtils.isAndroid()) {

            return AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceId(\""
                            + androidId + "\")"
            );

        } else if (PlatformUtils.isIOS()) {

            if (iosAccessibilityId == null ||
                    iosAccessibilityId.isBlank()) {

                throw new IllegalArgumentException(
                        "iOS locator is not configured for: " + androidId
                );
            }

            return AppiumBy.accessibilityId(iosAccessibilityId);

        } else {

            throw new IllegalStateException(
                    "Unsupported mobile platform"
            );
        }
    }
}
