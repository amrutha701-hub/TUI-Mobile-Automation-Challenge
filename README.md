# TUI Mobile Automation Challenge

## 1. Project Overview

This project is a mobile test automation framework developed
for the TUI Challenge application.

The framework is built using Java, Appium, Cucumber BDD,
Maven, and the Page Object Model (POM) design pattern.

It is designed to provide:

- Reusable mobile automation components
- Android and iOS driver support
- Platform-aware element locators
- Externalized test data
- BDD test scenarios
- Automated test assertions
- Cucumber HTML reporting
- Failure screenshot capture
- Terminal-based test execution
- Extensibility for cloud execution

The framework has been successfully executed on an
Android emulator with all five automated scenarios passing.

iOS driver initialization is implemented. iOS-specific
locators and interactions will be completed when an
iOS application build becomes available.

---

## 2. Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 17 | Automation programming language |
| Maven | Dependency management and test execution |
| Appium Java Client 10 | Mobile automation |
| Appium Server 4 | Mobile automation server |
| Selenium WebDriver | Element interaction and waits |
| Cucumber JVM 8 | BDD framework |
| JUnit Platform | Test execution and assertions |
| Jackson JSON | External test data management |
| UiAutomator2 | Android automation |
| XCUITest | iOS automation driver |
| Git | Version control |

Exact dependency versions are maintained in pom.xml.

---

## 3. Framework Architecture

The framework follows the Page Object Model design pattern.

Execution flow:

Cucumber Feature Files
|
v
Step Definitions
|
v
Page Objects
|
v
Platform-Aware Locators
|
v
BasePage
|
v
Appium Driver
|
v
Android / iOS Device

### Framework Components

**DriverFactory.java**

Creates Appium driver instances based on platform
and execution configuration.

Supports:

- Local Android execution
- Local iOS driver initialization
- Configurable cloud execution

**DriverManager.java**

Manages Appium driver instances using ThreadLocal.

Provides driver initialization, retrieval, and cleanup.

**BasePage.java**

Contains reusable mobile automation methods:

- Wait for element visibility
- Click elements
- Enter text
- Retrieve element text
- Check element visibility
- Scroll

**PlatformUtils.java**

Identifies the platform from the active Appium session.

**PlatformLocator.java**

Selects platform-specific locator strategies.

Android uses UiAutomator resource IDs.

iOS is designed to use accessibility identifiers
once the iOS application has been inspected.

**LoginPage.java**

Handles:

- Username entry
- Password entry
- DOB selection
- Login submission
- Login validation elements

**SearchResultsPage.java**

Handles:

- All tab
- Hotels tab
- Holidays tab
- Search result content retrieval

**JsonDataReader.java**

Loads external JSON test data.

**TestHooks.java**

Handles:

- Appium driver initialization
- Driver cleanup
- Failure screenshot attachment

**ChallengeSteps.java**

Contains Cucumber step definitions.

**RunCucumberTest.java**

Configures Cucumber execution and reporting.

---

## 4. Automated Test Scenarios

Exactly five automated scenarios have been implemented.

| Test ID | Scenario | Validation |
|---------|----------|------------|
| TC01 | Successful Login | Verify successful navigation to search results |
| TC02 | Mandatory DOB Validation | Verify required-field validation |
| TC03 | Hotels Filtering | Verify expected hotel names |
| TC04 | Holidays Filtering | Verify expected holiday names |
| TC05 | All Tab Results | Verify hotel and holiday results |

### TC01: Successful Login

- Enter username and password
- Select DOB using date-picker text input
- Confirm DOB
- Submit login
- Verify All, Hotels, and Holidays tabs

### TC02: Mandatory DOB Validation

- Enter username and password
- Leave DOB empty
- Submit login
- Verify DOB required validation appears

### TC03: Hotels Filtering

- Log in successfully
- Select Hotels tab
- Verify expected hotel names:
   - H10 London Waterloo
   - Melia White House

### TC04: Holidays Filtering

- Log in successfully
- Select Holidays tab
- Verify expected holiday names:
   - Riu Madeira
   - Pestana Vila Lido Madeira

### TC05: All Tab Results

- Log in successfully
- Select All tab
- Verify both hotel and holiday content:
   - Hotel: H10 London Waterloo
   - Holiday: Riu Madeira

Expected results are externalized in JSON.

All five scenarios have passed during Android emulator execution.

---

## 5. Prerequisites

Install the following:

1. Java JDK 17
2. Maven 3.9+
3. Node.js and npm
4. Appium Server
5. Android SDK
6. Android platform-tools
7. Android emulator or physical device
8. Appium UiAutomator2 driver

Ensure JAVA_HOME and ANDROID_HOME are configured.

Add the required Java, Maven, Android SDK, and
platform-tools directories to PATH.

### Verify Java

```bash
java -version
```

### Verify Maven

```bash
mvn -version
```

### Verify Appium

```bash
appium -v
```

### Install UiAutomator2

If the driver is not installed:

```bash
appium driver install uiautomator2
```

### Verify Android Device

```bash
adb devices
```

Expected example:

```text
List of devices attached
emulator-5554    device
```

---

## 6. Clone and Execute

### Step 1: Clone Repository

```bash
git clone <repository-url>
```

Navigate to the cloned project directory.

```bash
cd TUI-Mobile-Automation-Challenge-starter
```

Replace the placeholder URL with the actual Git repository URL.

### Step 2: Configure APK

Place the Android application at:

```text
apps/TUIChallengeApp.apk
```

Ensure the APK path matches the configuration.

### Step 3: Start Android Emulator

Start the configured Android emulator.

Verify the device:

```bash
adb devices
```

### Step 4: Start Appium Server

Open a separate terminal:

```bash
appium
```

Default Appium server URL:

```text
http://127.0.0.1:4723
```

### Step 5: Configure Execution

Configuration file:

```text
src/test/resources/config/config.properties
```

Example:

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

Update device.udid according to the connected device.

### Step 6: Execute Tests

From the project root directory:

```bash
mvn clean test
```

This command compiles the project and executes
the configured Cucumber scenarios.

### Successful Execution

Example:

```text
Tests run: 5
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

---

## 7. External Test Data

Test data is maintained in:

```text
src/test/resources/testdata/testdata.json
```

The file contains:

- Valid login credentials
- Date of birth
- Expected hotel names
- Expected holiday names
- Expected All-tab results

The framework retrieves values using JsonDataReader.

### DOB Handling

The Android date picker supports text input mode.

Example test data:

```json
{
  "users": {
    "valid": {
      "username": "test",
      "password": "test",
      "dateOfBirth": "03032002"
    }
  }
}
```

The DOB value uses MMDDYYYY format.

The application formats the entered value as:

03/03/2002

The automation compares the formatted input
with the expected value before confirming the date.

---

## 8. Test Reports

Cucumber reports are generated after test execution.

HTML report:

```text
target/cucumber-reports/cucumber.html
```

JSON report:

```text
target/cucumber-reports/cucumber.json
```

JUnit XML report:

```text
target/cucumber-reports/cucumber.xml
```

The HTML report contains:

- Executed scenarios
- Passed and failed steps
- Execution results
- Failure details
- Screenshots for failed scenarios

---

## 9. Android and iOS Support

The framework is designed for cross-platform automation.

### Android

Android execution uses:

- AndroidDriver
- UiAutomator2
- Android resource IDs
- Android-specific DOB interaction

Android execution has been successfully validated.

### iOS

The framework includes:

- IOSDriver initialization
- XCUITestOptions
- Platform detection
- Platform-aware locator resolution
- Separation of Android-specific DOB behavior

iOS-specific locators and date-picker interaction
will be implemented after receiving an iOS build.

The current Android scenarios cannot yet be executed
unchanged against an iOS application.

Local iOS execution requires a compatible macOS/Xcode
environment and an iOS simulator or physical device.

Cloud-based iOS execution is another supported
architectural option, subject to provider configuration.

---

## 10. Cloud Execution

DriverFactory contains a configurable cloud execution path.

Cloud configuration includes:

```properties
execution=cloud

cloud.server.url=
cloud.username=
cloud.access.key=
cloud.app.id=
cloud.options.prefix=bstack:options
```

Cloud execution requires:

- Device cloud provider account
- Valid authentication credentials
- Uploaded application build
- Appropriate provider capabilities
- Compatible Android or iOS devices

Cloud execution has not yet been validated.

Credentials should be supplied securely rather than
committed to source control.

---

## 11. Troubleshooting

### Appium Connection Failure

Verify that Appium Server is running.

Check the configured server URL and port.

### Device Not Found

Run:

```bash
adb devices
```

Verify that the device UDID matches the configuration.

### Element Not Found

Use Appium Inspector to verify:

- Resource ID
- Accessibility ID
- XPath
- Element visibility
- Current application screen

### DOB Selection Failure

Verify:

- DOB input format
- Text input mode
- Formatted DOB value
- Confirmation button interaction

### Test Failure

Open the Cucumber HTML report.

Review the failed step, exception details,
and attached screenshot.

---

## 12. Framework Reusability

The framework separates:

- Test scenarios
- Step definitions
- Page Objects
- Driver management
- Platform-specific locators
- Test data
- Configuration
- Reporting

For another application, the existing driver,
configuration, test-data, and reporting infrastructure
can be reused.

Application-specific Page Objects, locators,
test data, and scenarios must be adapted.

---

## 13. Current Execution Status

| Component | Status |
|-----------|--------|
| Android emulator execution | Verified |
| Five automated scenarios | Passed |
| Maven terminal execution | Verified |
| Page Object Model | Implemented |
| External JSON test data | Implemented |
| Cucumber HTML reporting | Implemented |
| Failure screenshots | Implemented |
| Android/iOS driver factory | Implemented |
| Platform-aware locator utility | Implemented |
| iOS application execution | Pending |
| Cloud execution | Not yet validated |

---

## 14. Design Decisions

See DECISIONS.md for:

- Framework architecture rationale
- AI-assisted development and corrections
- Risk-based scenario selection
- Future improvements
- Android/iOS CI execution strategy