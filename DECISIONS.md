# \# Engineering Decisions

#

# \## TUI Mobile Automation Challenge

#

# This document explains the architecture, implementation decisions, test coverage, execution evidence, technical improvements, and remaining limitations of the TUI Mobile Automation Challenge framework.

#

# \---

#

# \## 1. Project Structure and Design Decisions

#

# The framework was developed using:

#

# \- Java 17

# \- Maven

# \- Appium

# \- Selenium WebDriver

# \- Cucumber BDD

# \- TestNG

# \- Page Object Model (POM)

# \- GitHub Actions

# \- BrowserStack App Automate

#

# The primary objective is to build a reusable, maintainable, and extensible mobile automation framework.

#

# \### Framework Components

#

# \*\*DriverFactory\*\*

#

# Creates Android, iOS, and cloud Appium sessions based on execution configuration.

#

# \*\*DriverManager\*\*

#

# Manages Appium driver instances using ThreadLocal.

#

# \*\*BasePage\*\*

#

# Provides reusable methods for element visibility, clicking, typing, retrieving text, explicit waits, and scrolling.

#

# \*\*LoginPage\*\*

#

# Encapsulates username, password, DOB selection, login submission, and validation.

#

# \*\*SearchResultsPage\*\*

#

# Handles the All, Hotels, and Holidays tabs and validates expected results.

#

# \*\*PlatformUtils\*\*

#

# Identifies the active mobile platform.

#

# \*\*PlatformLocator\*\*

#

# Resolves Android resource IDs and configurable iOS accessibility identifiers.

#

# \*\*JsonDataReader\*\*

#

# Loads external JSON test data.

#

# \*\*TestHooks\*\*

#

# Manages driver initialization, teardown, failure screenshots, and diagnostic information.

#

# \*\*ChallengeSteps\*\*

#

# Implements Cucumber step definitions.

#

# \*\*RunCucumberTest\*\*

#

# Integrates Cucumber with TestNG and configures reporting.

#

# \*\*RetryAnalyzer\*\*

#

# Implements TestNG IRetryAnalyzer with a maximum of one retry.

#

# \### Design Rationale

#

# The framework separates:

#

# 1\. Business scenarios

# 2\. Step definitions

# 3\. Page interactions

# 4\. Platform-specific locators

# 5\. Driver management

# 6\. Configuration and test data

# 7\. Reporting and retry handling

#

# This reduces duplication and allows common business scenarios to be reused across supported platforms.

#

# \---

#

# \## 2. Why These Five Scenarios Were Selected

#

# The five scenarios were selected based on:

#

# \- Business criticality

# \- Regression risk

# \- Validation coverage

# \- Available application functionality

# \- Execution reliability

#

# \### TC01: Successful Login

#

# Verifies that a user can:

#

# 1\. Enter valid credentials.

# 2\. Select a date of birth.

# 3\. Submit the login form.

# 4\. Navigate to the search results screen.

#

# This validates the application's primary entry point.

#

# \### TC02: Mandatory DOB Validation

#

# Verifies that submitting the login form without DOB displays the required-field validation message.

#

# This provides negative testing coverage.

#

# \### TC03: Hotels Filtering

#

# Verifies that selecting the Hotels tab displays the expected hotel results.

#

# Expected values are maintained in external JSON.

#

# \### TC04: Holidays Filtering

#

# Verifies that selecting the Holidays tab displays the expected holiday results.

#

# This validates category-specific result content.

#

# \### TC05: All Tab Results

#

# Verifies that selecting All displays the expected hotel and holiday results together.

#

# \### Why Other Scenarios Were Not Selected

#

# Hotel-details navigation was explored, but the available application build did not expose a reliable details flow.

#

# The selected scenarios therefore prioritize functionality that can be executed and asserted against the supplied application.

#

# \---

#

# \## 3. AI Usage and Human Corrections

#

# AI assistance supported:

#

# \- Initial Maven project structure

# \- DriverFactory and DriverManager design

# \- Page Object implementation

# \- Cucumber feature development

# \- Step definitions

# \- Reusable utility methods

# \- Debugging and troubleshooting

# \- CI configuration

# \- RetryAnalyzer implementation

# \- Documentation

#

# AI-generated suggestions were reviewed through code inspection, compilation, and test execution.

#

# \### Corrections Made

#

# \#### Android Locators

#

# Initial Appium ID locators failed during execution.

#

# The application was inspected using Appium Inspector, and Android UiAutomator selectors were adopted.

#

# \#### DOB Automation

#

# The initial implementation selected a hardcoded calendar date.

#

# The date picker was investigated, and text-input mode was identified.

#

# The implementation was updated to read DOB from external JSON.

#

# \#### DOB Formatting

#

# The application accepts an eight-digit MMDDYYYY input and formats it as MM/DD/YYYY.

#

# The automation validates the formatted date before confirmation.

#

# \#### Login Assertion

#

# The original assertion depended on a search-results root element that was not consistently detected.

#

# The assertion was updated to validate the results tabs.

#

# \#### Cucumber Test Discovery

#

# The initial draft tag prevented intended scenarios from executing.

#

# Executable scenarios were updated to use @smoke.

#

# \#### Java Compilation Issues

#

# Missing braces and Java syntax errors were identified and corrected through Maven compilation.

#

# \#### BrowserStack Scrolling

#

# Hotel and holiday result verification initially failed when the second result was outside the visible screen.

#

# The page object was updated to scroll before retrieving the second result.

#

# The updated framework subsequently completed a five-scenario BrowserStack CI run successfully.

#

# \#### BrowserStack DOB Locator

#

# An intermittent DOB locator failure was identified on Samsung Galaxy S24.

#

# The original XPath depended on an accessibility description that was not consistently available.

#

# Filtered Appium UI diagnostics confirmed the presence of an editable field inside the DOB dialog.

#

# A combined XPath strategy was introduced to support both the dialog-scoped input and the original accessibility-based locator.

#

# The updated locator has compiled successfully.

#

# Final BrowserStack verification of this latest locator change remains pending.

#

# \---

#

# \## 4. Android and iOS Architecture

#

# The framework is designed to accommodate Android and iOS using shared page objects and platform-specific configuration.

#

# \### Android

#

# Android execution uses:

#

# \- AndroidDriver

# \- UiAutomator2

# \- Android resource IDs

# \- Android-specific date-picker interactions

#

# Android execution has been verified locally and on BrowserStack.

#

# \### iOS

#

# The framework includes:

#

# \- IOSDriver

# \- XCUITestOptions

# \- Platform detection

# \- Configurable iOS accessibility identifiers

# \- Shared Page Object Model

# \- Provisional DOB text-field handling

# \- Provisional native picker-wheel handling

#

# \### Configurable iOS Locators

#

# iOS locator configuration is maintained in:

#

# ```text

# src/test/resources/config/ios-locators.properties

# ```

#

# PlatformLocator reads the configured iOS accessibility identifier when an iOS session is active.

#

# Android continues using its existing resource IDs.

#

# This avoids duplicating common page-object methods.

#

# \### iOS DOB Strategy

#

# The provisional iOS implementation supports two possible date-entry approaches:

#

# 1\. XCUIElementTypeTextField

# 2\. XCUIElementTypePickerWheel

#

# The actual iOS application may require different control selection, date formatting, picker ordering, or confirmation behavior.

#

# These interactions must be validated against the actual application.

#

# \### Current iOS Limitation

#

# The available application build is Android APK only.

#

# An iOS IPA and verified accessibility identifiers are not currently available.

#

# Therefore:

#

# \- iOS driver configuration is implemented.

# \- iOS locator configuration is implemented.

# \- Provisional iOS DOB handling is implemented.

# \- Complete iOS scenario execution is not verified.

#

# The framework is prepared for future iOS integration but should not be represented as fully validated iOS automation.

#

# \---

#

# \## 5. GitHub Actions CI Implementation

#

# \### Original Design

#

# The initial project proposed a CI pipeline using Jenkins or GitHub Actions.

#

# This was identified as a major gap during review.

#

# \### Implemented Solution

#

# GitHub Actions has now been implemented.

#

# Workflow:

#

# ```text

# .github/workflows/android-ci.yml

# ```

#

# \### Workflow Triggers

#

# \- Push to main

# \- Pull request targeting main

# \- Manual execution

#

# \### CI Execution Flow

#

# 1\. GitHub Actions starts an Ubuntu runner.

# 2\. The repository is checked out.

# 3\. Java 17 is configured.

# 4\. BrowserStack configuration is validated.

# 5\. Maven executes Cucumber scenarios through TestNG.

# 6\. BrowserStack provides the Android device.

# 7\. Test reports are generated.

#

# \### CI Security

#

# BrowserStack credentials are supplied through GitHub Secrets.

#

# The workflow uses read-only repository permissions.

#

# Credentials are not hardcoded in the workflow.

#

# \### Verified CI Execution

#

# A complete GitHub Actions BrowserStack execution previously passed all five scenarios.

#

# ```text

# Tests run: 5

# Failures: 0

# Errors: 0

# Skipped: 0

#

# BUILD SUCCESS

# ```

#

# \### Temporary Diagnostic Configuration

#

# The workflow was later temporarily restricted to Scenario 1 to investigate an intermittent Android DOB locator failure.

#

# During this diagnostic run:

#

# \- Scenario 1 was executed on BrowserStack.

# \- The initial attempt failed.

# \- RetryAnalyzer triggered one additional attempt.

# \- The second attempt passed.

# \- The final Maven build succeeded.

#

# Artifact uploads were temporarily disabled to reduce exposure of potentially sensitive diagnostic information.

#

# \### Pending CI Restoration

#

# Before final release validation:

#

# 1\. Restore execution of all five scenarios.

# 2\. Remove temporary diagnostic logging.

# 3\. Re-enable approved report uploads.

# 4\. Execute the complete suite on BrowserStack.

# 5\. Preserve final execution evidence.

#

# The CI pipeline is implemented, but final regression verification after the latest changes remains pending.

#

# \---

#

# \## 6. Execution Evidence

#

# The original repository did not include committed execution evidence.

#

# This was identified as a major review gap.

#

# \### Implemented Evidence Structure

#

# ```text

# evidence/

# &#x20;   local-android/

# &#x20;   browserstack-ci/

# &#x20;   retry-verification/

# ```

#

# \### Local Android Evidence

#

# The local Android evidence folder contains execution evidence from the Android emulator.

#

# \### BrowserStack CI Evidence

#

# The BrowserStack CI evidence folder contains:

#

# \- Cucumber JSON report

# \- Execution summary

#

# A previous complete CI execution verified all five scenarios passing.

#

# \### Retry Verification Evidence

#

# The retry verification folder contains a summary of the controlled Cucumber retry test.

#

# \### Evidence Security

#

# Generated reports may contain:

#

# \- Usernames

# \- Test data

# \- Device information

# \- Environment properties

# \- Screenshots

# \- Stack traces

#

# Therefore, raw reports are reviewed before being committed.

#

# Raw Surefire XML containing potentially sensitive information is excluded from Git.

#

# The Maven target directory remains excluded from version control.

#

# Selected evidence is copied into dedicated evidence folders.

#

# \---

#

# \## 7. TestNG Migration and RetryAnalyzer

#

# \### Original Implementation

#

# The initial framework used Cucumber with JUnit Platform.

#

# The reviewer identified that no RetryAnalyzer was implemented.

#

# \### Implemented Solution

#

# The framework was migrated to TestNG.

#

# The updated runner extends:

#

# ```java

# AbstractTestNGCucumberTests

# ```

#

# The Cucumber scenario execution method uses:

#

# ```java

# retryAnalyzer = RetryAnalyzer.class

# ```

#

# \### Retry Implementation

#

# RetryAnalyzer implements:

#

# ```java

# IRetryAnalyzer

# ```

#

# The maximum retry count is:

#

# ```java

# MAX\_RETRIES = 1

# ```

#

# This permits one additional attempt after a failed test.

#

# \### Retry Verification

#

# Retry behavior was verified using:

#

# 1\. A standalone TestNG verification test.

# 2\. A controlled Cucumber scenario.

# 3\. A BrowserStack login scenario that passed on retry.

#

# \### Controlled Cucumber Results

#

# ```text

# Attempt 1: FAILED intentionally

# RetryAnalyzer triggered

# Attempt 2: PASSED

#

# Tests run: 2

# Failures: 0

# Errors: 0

# Skipped: 1

#

# BUILD SUCCESS

# ```

#

# \### Retry Design Considerations

#

# Retries are limited to one additional attempt.

#

# A successful retry does not prove the original failure has been fixed.

#

# Intermittent failures must still be investigated.

#

# The initial failure and retry outcome should be retained in execution evidence when safe to do so.

#

# \---

#

# \## 8. Parallel Android and iOS Execution

#

# The framework uses ThreadLocal driver management to support driver isolation.

#

# Parallel execution would require:

#

# \- Independent devices

# \- Separate Appium sessions

# \- Appropriate runner configuration

# \- Device-specific ports

# \- Independent reporting

# \- Correct test-data isolation

#

# Examples:

#

# \*\*Android\*\*

#

# Separate UiAutomator2 system ports.

#

# \*\*iOS\*\*

#

# Separate WebDriverAgent ports.

#

# \### Current Status

#

# Parallel Android/iOS execution has not been validated.

#

# Future implementation may use separate GitHub Actions jobs for Android and iOS.

#

# iOS execution requires the actual application build and verified locators.

#

# \---

#

# \## 9. Improvements Given More Time

#

# The following improvements remain candidates for future development:

#

# \- Additional negative and boundary-value scenarios

# \- Accessibility testing

# \- Visual regression testing

# \- Network-condition testing

# \- Localization coverage

# \- Performance measurements

# \- API-based test setup and cleanup

# \- Application upgrade testing

# \- Broader device and OS coverage

# \- Parallel execution validation

# \- Complete iOS application validation

# \- More robust diagnostic reporting

# \- Flaky-test investigation and quarantine

# \- Further refinement of retry reporting

# \- Review of deprecated Cucumber TestNG APIs

#

# \---

#

# \## 10. Final Validation Status

#

# \### Verified

#

# \- Java and Maven compilation

# \- Local Android execution

# \- Five original Cucumber scenarios passing locally

# \- Previous complete BrowserStack execution with five scenarios passing

# \- GitHub Actions CI integration

# \- TestNG migration

# \- RetryAnalyzer behavior

# \- Controlled Cucumber retry execution

# \- BrowserStack retry execution

# \- Committed execution evidence

#

# \### Implemented but Awaiting Final Validation

#

# \- Latest combined Android DOB locator

# \- Full five-scenario CI regression after recent changes

# \- Restoration of standard CI report uploads

# \- Provisional iOS DOB interactions

#

# \### Not Yet Verified

#

# \- Complete iOS application execution

# \- Actual iOS accessibility identifiers

# \- Parallel Android/iOS execution

#

# \### Engineering Conclusion

#

# The framework now includes implemented CI, committed execution evidence, TestNG-based retry handling, and improved cross-platform configuration.

#

# Android automation has been verified through local and BrowserStack execution.

#

# The latest Android changes require final regression verification.

#

# The iOS architecture is extensible, but complete iOS execution remains unverified until the application build and actual accessibility identifiers are available.
