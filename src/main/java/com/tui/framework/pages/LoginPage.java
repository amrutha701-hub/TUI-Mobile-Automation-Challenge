package com.tui.framework.pages;

import com.tui.framework.driver.DriverManager;
import com.tui.framework.utils.PlatformLocator;
import com.tui.framework.utils.PlatformUtils;

import io.appium.java_client.AppiumBy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class LoginPage extends BasePage {

    // Common platform-aware locators

    private final By username =
        PlatformLocator.get("username_input_field", null);

    private final By password =
        PlatformLocator.get("password_input_field", null);

    private final By dateOfBirth =
        PlatformLocator.get("date_of_birth_field", null);

    private final By submitButton =
        PlatformLocator.get("login_form_submit_button", null);

    private final By searchResultScreen =
        PlatformLocator.get("search_result_screen_root", null);

    private final By dobError =
        PlatformLocator.get("date_of_birth_field_error", null);


    // Android-specific locators

    private final By calendarIcon =
        AppiumBy.xpath(
            "//android.view.View[@resource-id='date_of_birth_field_calendar_icon']/android.widget.Button"
        );

    private final By year2026 =
        AppiumBy.xpath(
            "//android.widget.TextView[@text='Navigate to year 2026']/android.view.View"
        );

    private final By confirmButton =
        AppiumBy.xpath(
            "//android.widget.TextView[@text='Confirm']"
        );

    private final By dobDialog =
        AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"date_of_birth_dialog\")"
        );

    private final By day10 =
        AppiumBy.xpath(
            "(//android.view.View[@resource-id='date_of_birth_dialog']" +
            "/descendant::android.view.View/android.widget.TextView" +
            "[contains(@text,'December')])[11]"
        );

    private final By dobConfirmButton =
        AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"date_of_birth_dialog_confirm_button\")"
        );

    private final By switchToTextMode =
        AppiumBy.accessibilityId("Switch to text input mode");

    private final By dobInput =
        AppiumBy.xpath(
            "//*[@resource-id='date_of_birth_dialog']//android.widget.EditText" +
            " | " +
            "//android.widget.TextView[@content-desc='Date, MM/DD/YYYY']" +
            "/ancestor::android.widget.EditText"
        );

    private final By dobConfirm =
        AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"date_of_birth_dialog_confirm_button\")"
        );


    // Common login methods

    public void enterUsername(String user) {
        type(username, user);
    }

    public void enterPassword(String pass) {
        type(password, pass);
    }

    public void clickSubmit() {
        tap(submitButton);
    }

    public boolean isLoginSuccessful() {
        return displayed(searchResultScreen);
    }

    public boolean isDOBValidationDisplayed() {
        return displayed(dobError);
    }


    // Existing Android methods

    public void openDatePicker() {
        tap(calendarIcon);
        visible(dobDialog);
    }

    public void selectDay10() {
        tap(day10);
    }

    public void confirmDateOfBirth() {
        tap(dobConfirmButton);
    }

    public void selectYear(String year) {
        By yearLocator = AppiumBy.xpath(
            "//android.widget.TextView[@text='Navigate to year "
            + year + "']/android.view.View"
        );

        tap(yearLocator);
    }

    public void openYearSelection() {
        By yearDropdown = AppiumBy.xpath(
            "//android.widget.TextView[contains(@text,'December')]/android.widget.Button"
        );

        tap(yearDropdown);
    }


    // Android DOB implementation

    private void selectAndroidDateOfBirth(String dob) {

        openDatePicker();

        tap(switchToTextMode);

        String inputDOB = dob.replace("/", "");

        type(dobInput, inputDOB);

        String actualDOB =
            visible(dobInput).getAttribute("text");

        String expectedDOB =
            inputDOB.substring(0, 2) + "/" +
            inputDOB.substring(2, 4) + "/" +
            inputDOB.substring(4, 8);

        System.out.println("Expected DOB: " + expectedDOB);
        System.out.println("Actual DOB: " + actualDOB);

        if (!expectedDOB.equals(actualDOB)) {
            throw new AssertionError(
                "DOB mismatch! Expected: " + expectedDOB
                + ", Actual: " + actualDOB
            );
        }

        tap(dobConfirm);
    }


    // iOS DOB implementation
    // Supports text fields and three-wheel native date pickers.

    private void selectIOSDateOfBirth(String dob) {

        LocalDate date = LocalDate.parse(
            dob,
            DateTimeFormatter.ofPattern("MM/dd/uuuu")
        );

        tap(dateOfBirth);

        // Option 1: Text input
        List<WebElement> textFields =
            DriverManager.getDriver().findElements(
                AppiumBy.className("XCUIElementTypeTextField")
            );

        if (textFields.size() == 1 &&
            textFields.get(0).isDisplayed()) {

            WebElement input = textFields.get(0);

            input.clear();
            input.sendKeys(dob);

            return;
        }

        // Option 2: Native iOS picker wheels
        List<WebElement> wheels =
            DriverManager.getDriver().findElements(
                AppiumBy.className("XCUIElementTypePickerWheel")
            );

        if (wheels.size() == 3) {

            String month = date.format(
                DateTimeFormatter.ofPattern(
                    "MMMM", Locale.ENGLISH
                )
            );

            String day = String.valueOf(date.getDayOfMonth());
            String year = String.valueOf(date.getYear());

            // Provisional ordering: month, day, year.
            // Must be verified against the actual iOS application.
            wheels.get(0).sendKeys(month);
            wheels.get(1).sendKeys(day);
            wheels.get(2).sendKeys(year);

            return;
        }

        throw new IllegalStateException(
            "Unable to identify supported iOS DOB input. " +
            "Expected one text field or three picker wheels. " +
            "Actual text fields: " + textFields.size() +
            ", picker wheels: " + wheels.size()
        );
    }


    // Common DOB method used by Cucumber

    public void selectDateOfBirth(String dob) {

        if (PlatformUtils.isAndroid()) {

            selectAndroidDateOfBirth(dob);

        } else if (PlatformUtils.isIOS()) {

            selectIOSDateOfBirth(dob);

        } else {

            throw new IllegalStateException(
                "Unsupported platform for DOB selection"
            );
        }
    }
}