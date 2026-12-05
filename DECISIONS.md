# Engineering Decisions
## TUI Mobile Automation Challenge

### 1. Project Structure and Design Decisions

The framework was designed using Java, Appium, Cucumber BDD,
Maven, and the Page Object Model (POM).

The main objective was to build a reusable, maintainable,
and extensible automation framework.

The framework separates responsibilities as follows:

- DriverFactory: Creates Android, iOS, and cloud Appium sessions.
- DriverManager: Manages driver lifecycle using ThreadLocal.
- BasePage: Provides reusable actions, waits, and element interactions.
- LoginPage: Encapsulates login and DOB interactions.
- SearchResultsPage: Handles search result tabs and content validation.
- PlatformUtils: Identifies the active execution platform.
- PlatformLocator: Resolves platform-specific element locators.
- JsonDataReader: Retrieves externalized test data.
- TestHooks: Manages setup, teardown, and failure screenshots.
- ChallengeSteps: Implements Cucumber step definitions.
- RunCucumberTest: Configures Cucumber execution and reporting.

This design reduces duplication and separates test logic
from application-specific element interactions.

### 2. Why These Five Scenarios Were Selected

The five scenarios were selected based on business criticality,
regression risk, validation coverage, and functionality available
in the supplied application.

#### TC01: Successful Login

Verifies that a user can enter credentials, select a DOB,
submit the login form, and navigate to the search results screen.

This validates the application's primary entry point.

#### TC02: Mandatory DOB Validation

Verifies that submitting the login form without a DOB
displays the required-field validation message.

This provides negative testing coverage.

#### TC03: Hotels Filtering

Verifies that selecting Hotels displays the expected
hotel names.

Expected values are maintained in JSON.

#### TC04: Holidays Filtering

Verifies that selecting Holidays displays the expected
holiday property names.

This validates category-specific result content.

#### TC05: All Tab Results

Verifies that selecting All displays both hotel and
holiday results.

This validates the combined results view.

#### Why Other Scenarios Were Not Selected

Hotel details navigation was explored, but the available
application build did not expose a working details flow.

Therefore, the selected scenarios prioritize functionality
that can be reliably executed and asserted.

### 3. AI Usage and Human Corrections

AI assistance was used to support:

- Initial Maven project structure
- DriverFactory and DriverManager design
- Page Object implementation
- Cucumber feature and step definition development
- Reusable utility design
- Debugging and troubleshooting
- Documentation preparation

AI-generated suggestions were reviewed and verified
through application inspection and test execution.

#### Corrections Made

**Android Locators**

Initial Appium ID locators failed during execution.

The application was inspected using Appium Inspector,
and working Android UiAutomator selectors were adopted.

**DOB Automation**

The initial solution selected a hardcoded calendar date.

The date picker was investigated, and its text-input
mode was identified.

The implementation was updated to read DOB from JSON
and enter it using the supported input format.

**DOB Formatting**

The application accepts an eight-digit MMDDYYYY input
and formats the date for display.

The input and expected formatted value were aligned
to prevent false test failures.

**Login Assertion**

The initial assertion checked a search-results root element
that was not reliably detected.

The assertion was replaced with verification of the
All, Hotels, and Holidays tabs.

**Cucumber Test Discovery**

The initial @draft tag prevented scenario execution.

Executable scenarios were updated to use @smoke.

**Java Compilation Issues**

Missing closing braces in step definitions were
identified and corrected.

These corrections demonstrate that AI-generated code
was reviewed rather than accepted without validation.

### 4. Android and iOS Support

The framework uses a shared DriverFactory and
ThreadLocal DriverManager.

Android execution uses AndroidDriver and UiAutomator2.

iOS driver initialization uses IOSDriver and XCUITestOptions.

PlatformUtils detects the active platform.

PlatformLocator centralizes platform-specific locator
selection.

The Android DOB interaction is separated from the
future iOS implementation.

All five scenarios have passed on an Android emulator.

iOS execution has not been validated because an
iOS application build is not currently available.

Once available, iOS-specific accessibility identifiers
and date-picker interactions will be implemented.

### 5. CI and Parallel Android/iOS Execution

A future CI pipeline could use Jenkins or GitHub Actions
with separate Android and iOS execution jobs.

Each job would:

1. Check out the repository.
2. Prepare the required Java and Appium environment.
3. Configure the appropriate device.
4. Install or access the application build.
5. Execute Cucumber scenarios.
6. Generate test reports.
7. Publish reports and failure screenshots.

Android and iOS jobs would run in parallel using
independent devices and Appium sessions.

ThreadLocal driver management provides thread-level
driver isolation.

Parallel execution would additionally require
appropriate runner configuration and separate
device-specific ports.

For example:

- Android: Separate UiAutomator2 system ports.
- iOS: Separate WebDriverAgent ports.

Cloud credentials would be supplied through
secure CI secrets.

This CI design is proposed and has not yet been implemented.

### 6. Improvements Given More Time

The following improvements are proposed but not implemented:

- Additional negative and boundary-value scenarios
- Accessibility testing
- Visual regression testing
- Network-condition testing
- Localization coverage
- Performance measurements
- API-based test setup and cleanup
- Application upgrade testing
- Broader device and OS coverage
- Parallel execution validation
- Cloud execution verification
- iOS-specific Page Object implementation
- Improved logging and diagnostic reporting
- Flaky-test investigation and quarantine

### 7. Final Validation Status

The framework has been executed using:

```bash
mvn clean test
```

The final Android regression execution completed
with all five scenarios passing.

Implemented capabilities include:

- Page Object Model
- Reusable BasePage methods
- ThreadLocal driver management
- Android/iOS driver initialization
- Platform-aware locator resolution
- External JSON test data
- Cucumber BDD scenarios
- Cucumber HTML reports
- Failure screenshot capture

Android execution is verified.

iOS and cloud execution remain unverified.