package com.tui.framework.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import io.appium.java_client.AppiumBy;
import com.tui.framework.utils.PlatformUtils;
import com.tui.framework.utils.PlatformLocator;

public class LoginPage extends BasePage {

    private final By username =
            PlatformLocator.get(
                    "username_input_field",
                    null
            );

    private final By password =
            PlatformLocator.get(
                    "password_input_field",
                    null
            );

    private final By dateOfBirth =
            PlatformLocator.get(
                    "date_of_birth_field",
                    null
            );

    private final By submitButton =
            PlatformLocator.get(
                    "login_form_submit_button",
                    null
            );
    private final By searchResultScreen =
            AppiumBy.id("search_result_screen_root");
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
    private final By dobError =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceId(\"date_of_birth_field_error\")"
            );
    private final By switchToTextMode =
            AppiumBy.accessibilityId(
                    "Switch to text input mode"
            );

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


    public void enterUsername(String user) {
        type(username, user);
    }

    public void enterPassword(String pass) {
        type(password, pass);
    }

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

    public void clickSubmit() {
        tap(submitButton);
    }

   /* public void confirmDateOfBirth() {
        tap(confirmButton);
    }*/

    public boolean isLoginSuccessful() {
        return displayed(searchResultScreen);
    }
    public boolean isDOBValidationDisplayed() {
        return displayed(dobError);
    }
    private void selectAndroidDateOfBirth(String dob) {

        openDatePicker();

        tap(switchToTextMode);

        // Remove separators before entering
        String inputDOB = dob.replace("/", "");

        type(dobInput, inputDOB);

        // Read the formatted date from the input field
        String actualDOB = visible(dobInput).getAttribute("text");

        // Format expected DOB as MM/DD/YYYY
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
    public void selectDateOfBirth(String dob) {

        if (PlatformUtils.isAndroid()) {
            selectAndroidDateOfBirth(dob);

        } else if (PlatformUtils.isIOS()) {
            throw new UnsupportedOperationException(
                    "iOS DOB selection will be implemented after inspecting the iOS app"
            );

        } else {
            throw new IllegalStateException(
                    "Unsupported platform for DOB selection"
            );
        }
    }

}
