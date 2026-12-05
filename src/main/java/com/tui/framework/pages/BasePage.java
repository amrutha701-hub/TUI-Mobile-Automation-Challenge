package com.tui.framework.pages;
import com.tui.framework.driver.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Map;

public abstract class BasePage {
    protected final WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tap(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement e = visible(locator);
        e.clear();
        e.sendKeys(text);
    }

    protected String text(By locator) {
        return visible(locator).getText();
    }

    protected boolean displayed(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void scrollDown() {
        DriverManager.getDriver().executeScript("mobile: scrollGesture", Map.of("left", 100, "top", 200, "width", 800, "height", 1200, "direction", "down", "percent", 0.8));
    }

    protected By accessibilityId(String value) {
        return AppiumBy.accessibilityId(value);
    }
}
