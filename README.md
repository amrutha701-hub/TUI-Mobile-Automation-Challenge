# TUI Mobile Automation Challenge

## Project Overview

A reusable mobile test automation framework for the TUI Challenge application, developed using Java 17, Maven, Appium, Cucumber BDD, TestNG, and the Page Object Model (POM).

The framework provides:

- Reusable page objects and mobile automation utilities

- Android execution on local emulators and BrowserStack App Automate

- Android and iOS driver configuration

- Platform-aware locator management

- Configurable iOS accessibility identifiers

- External JSON test data

- Cucumber BDD scenarios and TestNG assertions

- TestNG RetryAnalyzer for failed scenarios

- GitHub Actions continuous integration

- Cucumber HTML, JSON, and JUnit XML reports

- Failure screenshots and filtered diagnostic logging

- ThreadLocal driver management

- Local and cloud execution profiles

### Execution Status

Five Cucumber scenarios have passed on a local Android emulator and in a previous complete BrowserStack CI execution.

A later BrowserStack diagnostic execution also verified that TestNG RetryAnalyzer recovered a failed login scenario on its second attempt.

The latest Android DOB locator improvement has been committed locally but requires further BrowserStack verification.

**iOS status:** The framework includes iOS driver configuration, configurable locator support, and provisional DOB interaction handling. Actual iOS execution has not been verified because the iOS application build and confirmed accessibility identifiers are unavailable.

---

## Technology Stack

| Technology | Purpose |

|---|---|

| Java 17 | Automation programming language |

| Maven | Dependency management and test execution |

| Appium Java Client | Mobile automation |

| Selenium WebDriver | Element interaction and explicit waits |

| Cucumber JVM | BDD scenarios |

| TestNG | Test execution, assertions, and retry handling |

| UiAutomator2 | Android automation |

| XCUITest | iOS automation driver configuration |

| Jackson | External JSON test data |

| BrowserStack App Automate | Cloud mobile execution |

| GitHub Actions | Continuous integration |

| Git | Version control |

See `pom.xml` for dependency versions.

---

## Framework Architecture

### Execution Flow

```text

Cucumber Feature Files

&#x20;         |

&#x20;         v

Step Definitions

&#x20;         |

&#x20;         v

Page Object Model

&#x20;         |

&#x20;         v

BasePage / PlatformLocator

&#x20;         |

&#x20;         v

DriverFactory / DriverManager

&#x20;         |

&#x20;         v

Local Appium / BrowserStack

&#x20;         |

&#x20;         v

Android Device / iOS Device

&#x20;         |

&#x20;         v

TestNG + Cucumber Reports

```

Android execution is verified.

iOS architecture is implemented provisionally and requires application-specific configuration and validation.

### Framework Components

**DriverFactory.java**

Creates Appium sessions using AndroidDriver, IOSDriver, or cloud capabilities based on configuration.

**DriverManager.java**

Manages Appium driver instances using ThreadLocal.

**BasePage.java**

Provides reusable methods for:

- Element visibility

- Clicking

- Text entry

- Text retrieval

- Explicit waits

- Scrolling

**PlatformUtils.java**

Identifies the active mobile platform.

**PlatformLocator.java**

Resolves platform-specific locators.

Android uses resource IDs.

iOS uses accessibility identifiers loaded from configuration.

**LoginPage.java**

Handles:

- Username entry

- Password entry

- Date-of-birth selection

- Login submission

- Validation messages

**SearchResultsPage.java**

Handles:

- All tab

- Hotels tab

- Holidays tab

- Result verification

**JsonDataReader.java**

Loads external JSON test data.

**TestHooks.java**

Handles:

- Driver initialization

- Failure screenshots

- Diagnostic capture

- Driver cleanup

**RetryAnalyzer.java**

Implements TestNG IRetryAnalyzer with a maximum of one retry.

**RunCucumberTest.java**

Integrates Cucumber with TestNG and configures execution and reporting.

---

## Automated Test Scenarios

Five release-confidence scenarios are implemented.

| ID | Scenario | Validation |

|---|---|---|

| TC01 | Successful Login | Login succeeds and results tabs appear |

| TC02 | Mandatory DOB Validation | Required DOB validation appears |

| TC03 | Hotels Filtering | Expected hotel results appear |

| TC04 | Holidays Filtering | Expected holiday results appear |

| TC05 | All Tab Results | Hotel and holiday results appear together |

### Scenario Details

**TC01: Successful Login**

- Enter valid username and password.

- Select date of birth.

- Submit login.

- Verify the results screen.

**TC02: Mandatory DOB Validation**

- Enter username and password.

- Leave DOB empty.

- Submit login.

- Verify the required-field validation.

**TC03: Hotels Filtering**

- Log in.

- Select Hotels.

- Validate H10 London Waterloo and Melia White House.

**TC04: Holidays Filtering**

- Log in.

- Select Holidays.

- Validate Riu Madeira and Pestana Vila Lido Madeira.

**TC05: All Tab Results**

- Log in.

- Select All.

- Validate the expected hotel and holiday results.

Expected values are maintained in external JSON test data.

---

## Prerequisites

For local Android execution:

- Java JDK 17

- Maven 3.9+

- Node.js and npm

- Appium Server

- Android SDK

- Android emulator or physical device

- Appium UiAutomator2 driver

Configure JAVA\_HOME, ANDROID\_HOME, and PATH.

Verify installation:

```powershell

java -version

mvn -version

appium -v

adb devices

```

Install UiAutomator2 if required:

```powershell

appium driver install uiautomator2

```

For BrowserStack execution:

- BrowserStack App Automate account

- Uploaded Android application

- BrowserStack credentials

- Supported cloud device

A local emulator or Appium server is not required for BrowserStack execution.

---

## Clone and Configure

Clone the repository:

```powershell

git clone https://github.com/amrutha701-hub/TUI-Mobile-Automation-Challenge.git

cd TUI-Mobile-Automation-Challenge

```

### Android Application

Place the Android APK at:

```text

apps/TUIChallengeApp.apk

```

The APK is not committed to the repository.

Obtain the application through an approved distribution method.

### Configuration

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

Update the device UDID according to:

```powershell

adb devices

```

---

## Local Android Execution

### Step 1: Start Android Emulator

Verify:

```powershell

adb devices

```

### Step 2: Start Appium

Open another terminal:

```powershell

appium

```

### Step 3: Execute Tests

```powershell

mvn clean test "-Dplatform=android" "-Dexecution=local"

```

### Local Execution Verification

All five original Cucumber scenarios passed locally after migration to TestNG.

The framework was also compiled successfully after the subsequent locator and iOS architecture changes.

---

## BrowserStack Cloud Execution

The framework supports Android execution through BrowserStack App Automate.

### Required Environment Variables

| Variable | Purpose |

|---|---|

| CLOUD\_USERNAME | BrowserStack username |

| CLOUD\_ACCESS\_KEY | BrowserStack access key |

| CLOUD\_APP\_ID | Uploaded application identifier |

| CLOUD\_SERVER\_URL | BrowserStack Appium endpoint |

| CLOUD\_DEVICE\_NAME | BrowserStack device |

| PLATFORM\_VERSION | Platform version |

Credentials must be stored securely.

Do not commit credentials to source control.

### Execute All Five Scenarios

```powershell

mvn clean test "-Dplatform=android" "-Dexecution=cloud"

```

### Execute a Specific Scenario

```powershell

mvn clean test "-Dplatform=android" "-Dexecution=cloud" "-Dcucumber.filter.name=Verify Hotels filtering"

```

### Verified BrowserStack Results

A previous complete GitHub Actions execution passed all five scenarios.

```text

Tests run: 5

Failures: 0

Errors: 0

Skipped: 0

BUILD SUCCESS

```

Evidence is available under:

```text

evidence/browserstack-ci/

```

### Latest Diagnostic Execution

A later targeted BrowserStack run investigated an intermittent DOB locator failure on Samsung Galaxy S24 running Android 14.

The first attempt failed while locating the DOB input.

TestNG RetryAnalyzer triggered one additional attempt, which passed.

```text

Tests run: 2

Failures: 0

Errors: 0

Skipped: 1

BUILD SUCCESS

```

The original failure is still important and is not considered resolved merely because the retry passed.

A combined Android DOB XPath has been implemented and compiled. Cloud verification of that latest change remains pending.

---

## GitHub Actions CI Pipeline

The project includes an implemented GitHub Actions workflow.

Workflow file:

```text

.github/workflows/android-ci.yml

```

### Workflow Triggers

- Push to main

- Pull request targeting main

- Manual workflow dispatch

### CI Execution Flow

```text

Git Push

&#x20;  |

&#x20;  v

GitHub Actions

&#x20;  |

&#x20;  v

Ubuntu Runner

&#x20;  |

&#x20;  v

Checkout Repository

&#x20;  |

&#x20;  v

Configure Java 17

&#x20;  |

&#x20;  v

Validate BrowserStack Configuration

&#x20;  |

&#x20;  v

Execute Maven + Cucumber + TestNG

&#x20;  |

&#x20;  v

BrowserStack Android Device

&#x20;  |

&#x20;  v

Generate Test Reports

```

### Security

BrowserStack credentials are stored using GitHub Secrets.

The workflow uses read-only repository permissions.

### CI Verification

The complete five-scenario Android workflow has previously passed on BrowserStack.

The current workflow has been temporarily configured to execute only Scenario 1 while investigating intermittent DOB input behavior.

Automatic artifact uploads are temporarily disabled during this diagnostic configuration.

**Before final release verification, restore the complete five-scenario execution and re-enable approved artifact uploads.**

---

## TestNG RetryAnalyzer

The framework uses TestNG instead of the original JUnit Platform runner.

Retry implementation:

```text

src/test/java/com/tui/retry/RetryAnalyzer.java

```

### Retry Configuration

```java

private static final int MAX\_RETRIES = 1;

```

When a scenario fails, TestNG can execute it one additional time.

### Example

```text

Attempt 1: FAILED

RetryAnalyzer triggered

Attempt 2: PASSED

```

### Verification

Retry behavior was verified using:

1\. A standalone TestNG retry verification test.

2\. A controlled Cucumber scenario.

3\. A BrowserStack execution where the initial login attempt failed and the retry passed.

The controlled Cucumber verification produced:

```text

Tests run: 2

Failures: 0

Errors: 0

Skipped: 1

BUILD SUCCESS

```

Retry evidence summary:

```text

evidence/retry-verification/README.md

```

Retries are limited to one additional attempt.

A successful retry does not automatically establish that the original failure is fixed.

---

## External Test Data

Test data is maintained in:

```text

src/test/resources/testdata/testdata.json

```

The file contains:

- Login test inputs

- Date of birth

- Expected hotel names

- Expected holiday names

- Expected All-tab results

The framework reads these values through JsonDataReader.

Sensitive credentials should not be stored in publicly accessible repositories.

---

## Android DOB Handling

The Android login flow uses the date-picker text-input mode.

The expected date format is:

```text

MM/DD/YYYY

```

Example:

```text

03/03/2002

```

The framework validates the formatted DOB before confirming the date.

### Locator Compatibility

The DOB input uses a combined XPath strategy to accommodate different Android UI hierarchies.

The locator supports:

- An EditText inside the DOB dialog

- The original accessibility-description-based XPath

The combined locator has compiled successfully.

Its latest BrowserStack execution result remains pending.

---

## Android and iOS Support

### Android

Android execution is implemented and verified.

Technologies:

- AndroidDriver

- UiAutomator2

- Android resource IDs

- Android-specific date-picker handling

Execution environments:

- Local Android emulator

- BrowserStack App Automate

### iOS

The framework includes:

- IOSDriver

- XCUITestOptions

- Platform detection

- Configurable iOS accessibility identifiers

- Shared Page Object Model

- Provisional text-field DOB handling

- Provisional native picker-wheel DOB handling

iOS locator configuration:

```text

src/test/resources/config/ios-locators.properties

```

Example:

```properties

username\_input\_field=

password\_input\_field=

date\_of\_birth\_field=

login\_form\_submit\_button=

```

Values are intentionally empty because the actual iOS application has not been inspected.

### iOS DOB Strategy

The provisional implementation supports two possible interaction types:

1\. XCUIElementTypeTextField

2\. XCUIElementTypePickerWheel

The actual iOS application may require different control selection, picker ordering, date formatting, or confirmation behavior.

These details must be validated after receiving the IPA.

### iOS Execution Status

**Not verified.**

Before iOS execution can be considered supported end-to-end:

1\. Obtain the iOS application build.

2\. Inspect actual accessibility identifiers.

3\. Populate ios-locators.properties.

4\. Verify iOS DOB interactions.

5\. Execute all five scenarios on an iOS device.

6\. Capture execution evidence.

The current architecture is prepared for iOS integration but does not establish successful iOS automation.

---

## Test Reports

Cucumber reports are generated under:

```text

target/cucumber-reports/

```

| Report | Location |

|---|---|

| HTML | target/cucumber-reports/cucumber.html |

| JSON | target/cucumber-reports/cucumber.json |

| JUnit XML | target/cucumber-reports/cucumber.xml |

Surefire reports are generated under:

```text

target/surefire-reports/

```

The target directory is excluded from Git.

Selected execution evidence is preserved separately.

---

## Execution Evidence

The repository includes dedicated evidence folders.

### Local Android

```text

evidence/local-android/

```

Contains committed local execution evidence.

### BrowserStack CI

```text

evidence/browserstack-ci/

```

Contains:

- Cucumber JSON report

- Execution summary

The verified complete BrowserStack run passed five scenarios.

### Retry Verification

```text

evidence/retry-verification/

```

Contains a summary of the controlled retry verification.

Raw Surefire XML containing potentially sensitive data is intentionally excluded from Git.

### Evidence Security

Before committing reports:

- Check for usernames and passwords.

- Review screenshots.

- Review logs and environment properties.

- Exclude sensitive execution artifacts.

- Avoid committing application binaries without permission.

---

## Troubleshooting

### Local Appium Connection Failure

Verify Appium is running:

```powershell

appium

```

Check:

```text

http://127.0.0.1:4723

```

### Android Device Not Found

Run:

```powershell

adb devices

```

Verify the configured UDID.

### BrowserStack Authentication Failure

Check:

- CLOUD\_USERNAME

- CLOUD\_ACCESS\_KEY

- CLOUD\_APP\_ID

Do not print access keys.

### Element Not Found

Check:

- Current application screen

- Element visibility

- Resource ID

- Accessibility identifier

- Locator hierarchy

- Scrolling requirements

### DOB Locator Timeout

Inspect the active date-picker mode and Android UI hierarchy.

A successful retry does not eliminate the need to investigate the original failure.

### RetryAnalyzer

Check whether the failed scenario is retried only once.

Review both initial and retry results.

### iOS Configuration Error

Verify that actual iOS accessibility identifiers are configured in:

```text

ios-locators.properties

```

Do not assume Android identifiers are valid for iOS.

---

## Framework Reusability

The following components are reusable:

- Driver management

- Configuration management

- Page Object Model

- Explicit waits

- JSON test-data loading

- Cucumber scenarios

- TestNG integration

- RetryAnalyzer

- Reporting

- GitHub Actions integration

Application-specific locators, test data, and interactions must be adapted when using the framework for another application.

---

## Current Implementation Status

| Component | Status |

|---|---|

| Java + Appium framework | Implemented |

| Page Object Model | Implemented |

| External JSON test data | Implemented |

| Five Cucumber scenarios | Implemented |

| Local Android execution | Verified: 5/5 passed |

| BrowserStack Android execution | Previously verified: 5/5 passed |

| GitHub Actions CI pipeline | Implemented |

| Execution evidence | Added |

| TestNG migration | Implemented and verified locally |

| RetryAnalyzer | Implemented and verified |

| Failure screenshot capture | Implemented |

| Android DOB locator improvement | Compiled; cloud validation pending |

| iOS driver configuration | Implemented |

| Configurable iOS locators | Implemented |

| Provisional iOS DOB handling | Implemented; unverified |

| Complete iOS application execution | Pending |

| Final full-suite CI regression | Pending |

---

## Design Decisions

See:

```text

DECISIONS.md

```

The document explains:

- Framework architecture

- Risk-based scenario selection

- AI-assisted development and review

- Platform-specific design

- GitHub Actions implementation

- Retry strategy

- Execution evidence

- Remaining limitations

---

## Before Committing or Pushing

1\. Confirm repository visibility and distribution permissions.

2\. Check Git identity and email configuration.

3\. Never commit BrowserStack credentials.

4\. Review Git status before staging.

5\. Do not blindly stage the apps directory.

6\. Exclude sensitive reports and backups.

7\. Validate Java compilation.

8\. Execute relevant tests.

9\. Verify GitHub Actions after pushing.

10\. Restore the full CI workflow after temporary diagnostic changes.
