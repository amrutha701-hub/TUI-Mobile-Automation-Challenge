package com.tui.hooks;
import com.tui.framework.driver.DriverFactory;
import com.tui.framework.driver.DriverManager;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TestHooks {
    @Before(order = 0)
    public void start() { DriverManager.setDriver(DriverFactory.createDriver()); }
    @After(order = 100)
    public void stop(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure screenshot");
            }
        } finally { DriverManager.quitDriver(); }
    }
}
