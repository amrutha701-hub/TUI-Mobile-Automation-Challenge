package com.tui.hooks;

import com.tui.framework.driver.DriverFactory;
import com.tui.framework.driver.DriverManager;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;

public class TestHooks {

    @Before(order = 0)
    public void start() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    @After(order = 100)
    public void stop(Scenario scenario) {

        try {
            AppiumDriver driver = null;

            try {
                driver = DriverManager.getDriver();
            } catch (IllegalStateException e) {
                System.err.println(
                    "Appium driver was not initialized."
                );
            }

            if (driver != null && scenario.isFailed()) {

                try {
                    byte[] screenshot =
                        driver.getScreenshotAs(OutputType.BYTES);

                    scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure screenshot"
                    );

                } catch (Exception e) {
                    System.err.println(
                        "Screenshot capture failed: "
                        + e.getClass().getSimpleName()
                    );
                }
            }

        } finally {
            DriverManager.quitDriver();
        }
    }
}