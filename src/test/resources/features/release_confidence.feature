@smoke
Feature: TUI Challenge release confidence

Scenario: 1 - Verify successful application login
    Given the TUI Challenge app is ready
    When the user enters valid login credentials
    And the user submits the login form
    Then the user should be logged in successfully

Scenario: 2 - Verify mandatory date of birth validation
  Given the TUI Challenge app is ready
  When the user enters username and password without date of birth
  And the user submits the login form
  Then the date of birth required validation should be displayed

Scenario: 3 - Verify Hotels filtering
    Given the user is logged into the TUI Challenge app
    When the user selects the Hotels tab
    Then hotel results should be displayed

Scenario: 4 - Verify Holidays filtering
      Given the user is logged into the TUI Challenge app
      When the user selects the Holidays tab
      Then the expected holiday results should be displayed

Scenario: 5 - Verify All tab displays hotels and holidays
  Given the user is logged into the TUI Challenge app
  When the user selects the All tab
  Then the expected hotel and holiday results should be displayed