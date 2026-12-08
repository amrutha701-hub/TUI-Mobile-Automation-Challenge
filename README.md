# TUI Mobile Automation Challenge

## Project Overview

A mobile test automation framework for the TUI Challenge application, built with Java 17, Maven, Appium, Cucumber BDD, and the Page Object Model (POM).

The framework provides:

- Reusable page objects and mobile automation utilities
- Android execution on a local emulator and BrowserStack App Automate
- Android/iOS driver initialization and platform-aware locator structure
- External JSON test data and automated assertions
- Cucumber HTML, JSON, and JUnit XML reports
- Failure screenshot capture and terminal-based execution
- ThreadLocal driver management

**Verified:** All five scenarios passed on a local Android emulator and on BrowserStack Google Pixel 8 Pro (Android 14), on December 7, 2026.

**iOS status:** iOS driver initialization is implemented, but iOS-specific locators and interactions require an iOS application build. iOS execution has not been validated.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Automation language |
| Maven | Dependency management and test execution |
| Appium Java Client | Mobile automation client |
| Appium Server | Local mobile automation server |
| Selenium WebDriver | Element interaction and waits |
| Cucumber JVM | BDD scenarios |
| JUnit Platform | Test runner |
| Jackson JSON | External test data |
| UiAutomator2 | Android automation |
| XCUITest | iOS driver support |
| BrowserStack App Automate | Android cloud execution |
| Git | Version control |

See `pom.xml` for exact dependency versions.

## Framework Architecture

Execution flow:

```text
Cucumber Feature Files
        |
        v
Step Definitions
        |
        v
Page Objects
        |
        v
Platform-Aware Locators / BasePage
        |
        v
DriverFactory / DriverManager
        |
        v
Local Appium or BrowserStack
        |
        v
Android Device (iOS path prepared, not validated)
```

### Components

- **DriverFactory.java:** Creates local Android/iOS or cloud Appium sessions based on configuration. Local uses `device.name`; cloud uses `cloud.device.name`.
- **DriverManager.java:** Manages driver instances with `ThreadLocal` and cleans up sessions.
- **BasePage.java:** Common wait, click, type, text, visibility, and scroll operations.
- **PlatformUtils.java / PlatformLocator.java:** Platform identification and platform-specific locator resolution.
- **LoginPage.java:** Username, password, DOB, login, and validation elements.
- **SearchResultsPage.java:** All, Hotels, Holidays tabs and result retrieval.
- **JsonDataReader.java:** Loads test data from JSON.
- **TestHooks.java:** Driver setup/teardown and failure screenshot attachment.
- **ChallengeSteps.java:** Cucumber step definitions.
- **RunCucumberTest.java:** Cucumber suite and report configuration.

## Automated Test Scenarios

| ID | Scenario | Validation |
|---|---|---|
| TC01 | Successful Login | Navigate successfully to search results |
| TC02 | Mandatory DOB Validation | Required DOB validation appears |
| TC03 | Hotels Filtering | Expected hotel names displayed |
| TC04 | Holidays Filtering | Expected holiday names displayed |
| TC05 | All Tab Results | Hotel and holiday results displayed together |

### Scenario Details

1. **Login:** Enter username/password, choose DOB using the date-picker text input, submit, and verify All, Hotels, and Holidays tabs.
2. **DOB validation:** Submit username/password without DOB and verify the required-field message.
3. **Hotels:** Log in, select Hotels, and validate `H10 London Waterloo` and `Melia White House`.
4. **Holidays:** Log in, select Holidays, and validate `Riu Madeira` and `Pestana Vila Lido Madeira`.
5. **All:** Log in, select All, and validate both `H10 London Waterloo` and `Riu Madeira`.

Expected results are externalized in JSON.

## Prerequisites

For local Android execution, install:

- JDK 17 and Maven 3.9+
- Node.js/npm and Appium Server
- Android SDK, platform-tools, and an Android emulator or device
- Appium UiAutomator2 driver

Configure `JAVA_HOME`, `ANDROID_HOME`, and `PATH` appropriately.

Verify installation:

```powershell
java -version
mvn -version
appium -v
adb devices
```

Install UiAutomator2 if necessary:

```powershell
appium driver install uiautomator2
```

For cloud execution, a BrowserStack App Automate account and uploaded Android APK are required. A local Appium server and local emulator are not required for BrowserStack cloud execution.

## Clone and Configure

Clone the repository using its actual GitHub URL:

```powershell
git clone <repository-url>
cd TUI-Mobile-Automation-Challenge
```

### Local APK

Place the Android application at:

```text
apps/TUIChallengeApp.apk
```

Ensure `app.path` resolves to the correct APK. **Do not commit an APK unless you have permission to distribute it.** If the APK is excluded from Git, obtain it separately and place it at the documented path.

### Local Configuration

Configuration file:

```text
src/test/resources/config/config.properties
```

Example (non-secret settings only):

```properties
platform=android
execution=local
appium.server.url=http://127.0.0.1:4723
app.path=apps/TUIChallengeApp.apk
device.name=Android Emulator
platform.version=
device.udid=emulator-5554
no.reset=false
```

Update `device.udid` to match `adb devices`. The local Android emulator configuration remains separate from cloud device configuration.

## Execute Tests Locally

1. Start the Android emulator and verify `adb devices` lists it as `device`.
2. Start Appium in a separate terminal:

   ```powershell
   appium
   ```

3. From the project root, run:

   ```powershell
   mvn clean test "-Dexecution=local"
   ```

**Verified result (December 7, 2026):** Local Android execution succeeded after cloud integration.

## BrowserStack Cloud Execution

**Verified environment:** BrowserStack App Automate, Google Pixel 8 Pro, Android 14, UiAutomator2.

The cloud driver reads `cloud.device.name` instead of the local `device.name`. `ConfigManager` maps dotted configuration keys to uppercase underscore-separated environment variables (for example, `cloud.device.name` becomes `CLOUD_DEVICE_NAME`).

### Required Environment Variables

| Variable | Purpose |
|---|---|
| `CLOUD_USERNAME` | BrowserStack username |
| `CLOUD_ACCESS_KEY` | BrowserStack access key (secret) |
| `CLOUD_APP_ID` | Uploaded app identifier (`bs://...`) |
| `CLOUD_SERVER_URL` | BrowserStack Appium hub URL |
| `CLOUD_DEVICE_NAME` | Exact supported BrowserStack device name |
| `PLATFORM_VERSION` | Optional Android platform version, if required by configuration |

Use the [BrowserStack capability builder](https://www.browserstack.com/app-automate/capabilities) for supported device identifiers and platform versions. The verified device in this project was `Google Pixel 8 Pro` on Android 14.

The cloud options prefix is configured as `bstack:options` through `cloud.options.prefix` in `config.properties` (or `CLOUD_OPTIONS_PREFIX`). The app identifier is configured separately from the local APK path.

**Security:** Set secrets in your local environment or an approved secret manager. Never place access keys in the README, source code, committed properties, screenshots, or logs. Rotate any access key that was previously exposed. Do not commit `.env` files or credentials. Check repository visibility and Git commit email before pushing.

### Run All Five Scenarios on BrowserStack

```powershell
mvn clean test "-Dexecution=cloud"
```

### Run Only Hotels Filtering on BrowserStack

```powershell
mvn clean test "-Dexecution=cloud" "-Dcucumber.filter.name=Verify Hotels filtering"
```

**Verified cloud result (December 7, 2026):**

```text
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

All five scenarios passed on BrowserStack after resolving authentication, cloud device selection, and transient connection issues.

## External Test Data and DOB Handling

Test data file:

```text
src/test/resources/testdata/testdata.json
```

Contains valid test login inputs, DOB, expected hotel/holiday names, and All-tab results. The framework reads it using `JsonDataReader`.

The Android DOB date picker supports text input. The test DOB is represented in `MMDDYYYY` format and displayed as `MM/DD/YYYY` (for example, `03032002` becomes `03/03/2002`). Automation checks the formatted value before confirming the date.

Keep real credentials and personal information out of committed test data.

## Test Reports

Generated after execution:

| Format | Path |
|---|---|
| HTML | `target/cucumber-reports/cucumber.html` |
| JSON | `target/cucumber-reports/cucumber.json` |
| JUnit XML | `target/cucumber-reports/cucumber.xml` |

Reports include scenario and step outcomes, failure details, and screenshots for failed scenarios when capture is available. The `target/` directory should not be committed.

## Android and iOS Support

### Android

Validated using `AndroidDriver`, UiAutomator2, Android resource IDs, and Android-specific DOB interaction, both locally and on BrowserStack.

### iOS

The framework includes `IOSDriver`, `XCUITestOptions`, platform detection, and platform-aware locator structure. iOS locators and DOB handling require an iOS build and inspection. Current Android scenarios cannot be assumed to run unchanged on iOS. Local iOS execution requires a compatible macOS/Xcode environment; iOS cloud execution has not been validated.

## Troubleshooting

- **Appium connection failure (local):** Verify Appium is running and `appium.server.url` matches its port.
- **Device not found (local):** Run `adb devices`; verify `device.udid`.
- **BrowserStack 401:** Confirm `CLOUD_USERNAME` and `CLOUD_ACCESS_KEY` are configured, without printing the key.
- **BrowserStack invalid device:** Confirm `CLOUD_DEVICE_NAME` is supported and the cloud driver uses `cloud.device.name`.
- **Cloud SSL handshake / connection reset:** Check endpoint reachability and retry isolated scenarios; a successful endpoint check does not rule out intermittent failures during long Appium sessions.
- **Element not found:** Inspect the active screen, element visibility, resource ID, accessibility ID, and locator using Appium Inspector.
- **DOB selection failure:** Verify date format, text-input mode, and confirmation interaction.
- **Test failure:** Inspect the Cucumber HTML report and available screenshots.
- **Cucumber selector warning:** A non-critical discovery warning may appear for the `features` classpath resource selector; it did not block successful execution.

## Framework Reusability

Driver management, configuration, test-data loading, reporting, and shared page utilities can be reused. Application-specific page objects, locators, test data, and scenarios must be adapted for another app.

## Current Execution Status

| Component | Status |
|---|---|
| Android emulator execution | Verified |
| BrowserStack Android cloud execution | Verified: 5/5 passed |
| Maven terminal execution | Verified |
| Page Object Model | Implemented |
| External JSON test data | Implemented |
| Cucumber reporting | Implemented |
| Failure screenshots | Implemented (when session available) |
| Android/iOS driver factory | Implemented |
| Platform-aware locator utility | Implemented |
| iOS application execution | Pending |

## Design Decisions

See `DECISIONS.md` for architecture rationale, AI-assisted development and corrections, risk-based scenario selection, future improvements, and Android/iOS CI execution strategy.

## Before Committing or Pushing

1. Ensure the repository is private or otherwise approved for public distribution.
2. Confirm Git uses your personal email, not an official company email.
3. Rotate previously exposed BrowserStack keys and check that no secrets exist in tracked files or commit history.
4. Review `git status` and `git diff`; do not blindly add the untracked `apps/` folder.
5. Validate the copied cloud driver and README in the Git clone before committing.
