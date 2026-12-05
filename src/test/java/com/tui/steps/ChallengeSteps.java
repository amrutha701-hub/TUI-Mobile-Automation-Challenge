package com.tui.steps;

import com.tui.framework.pages.LoginPage;
import com.tui.framework.pages.SearchResultsPage;
import com.tui.framework.utils.JsonDataReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChallengeSteps {

    LoginPage loginPage = new LoginPage();

    SearchResultsPage searchResultsPage = new SearchResultsPage();


    @Given("the TUI Challenge app is ready")
    public void appIsReady() {
        System.out.println("TUI Challenge app is ready");
    }


    // Scenario 1: Successful Login

    @When("the user enters valid login credentials")
    public void enterValidCredentials() {

        String username =
                JsonDataReader.get("users.valid.username");

        String password =
                JsonDataReader.get("users.valid.password");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);

        String dob =
                JsonDataReader.get("users.valid.dateOfBirth");

        loginPage.selectDateOfBirth(dob);
    }


    // Scenario 2: Mandatory DOB Validation

    @When("the user enters username and password without date of birth")
    public void enterCredentialsWithoutDOB() {

        String username =
                JsonDataReader.get("users.valid.username");

        String password =
                JsonDataReader.get("users.valid.password");

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }


    // Common Submit Step

    @When("the user submits the login form")
    public void submitLogin() {

        loginPage.clickSubmit();
    }


    // Scenario 1: Login Success Assertion

    @Then("the user should be logged in successfully")
    public void verifyLogin() {

        assertTrue(
                searchResultsPage.isSearchResultsPageDisplayed(),
                "Login failed: All, Hotels and Holidays tabs are not displayed"
        );
    }


    // Scenario 2: DOB Validation Assertion

    @Then("the date of birth required validation should be displayed")
    public void verifyDOBValidation() {

        assertTrue(
                loginPage.isDOBValidationDisplayed(),
                "DOB required validation message is not displayed"
        );
    }


    // Scenario 3: Login Prerequisite

    @Given("the user is logged into the TUI Challenge app")
    public void userIsLoggedIn() {

        enterValidCredentials();
        submitLogin();

        assertTrue(
                searchResultsPage.isSearchResultsPageDisplayed(),
                "Login failed before Hotels filtering"
        );
    }


    // Scenario 3: Click Hotels Tab

    @When("the user selects the Hotels tab")
    public void selectHotelsTab() {

        searchResultsPage.clickHotelsTab();
    }


    // Scenario 3: Verify Hotel Results
    @Then("hotel results should be displayed")
    public void verifyHotelResults() {

        String expectedFirst =
                JsonDataReader.get("expectedResults.hotels.firstResult");

        String expectedSecond =
                JsonDataReader.get("expectedResults.hotels.secondResult");

        String actualFirst =
                searchResultsPage.getFirstResultName();

        String actualSecond =
                searchResultsPage.getSecondResultName();

        assertEquals(
                expectedFirst,
                actualFirst.trim(),
                "First hotel name does not match"
        );

        assertEquals(
                expectedSecond,
                actualSecond.trim(),
                "Second hotel name does not match"
        );
    }
    @When("the user selects the Holidays tab")
    public void selectHolidaysTab() {

        searchResultsPage.clickHolidaysTab();
    }

    @Then("the expected holiday results should be displayed")
    public void verifyHolidayResults() {

        String expectedFirst =
                JsonDataReader.get("expectedResults.holidays.firstResult");

        String expectedSecond =
                JsonDataReader.get("expectedResults.holidays.secondResult");

        String actualFirst =
                searchResultsPage.getFirstResultName();

        String actualSecond =
                searchResultsPage.getSecondResultName();

        assertEquals(
                expectedFirst,
                actualFirst,
                "First holiday result does not match"
        );

        assertEquals(
                expectedSecond,
                actualSecond,
                "Second holiday result does not match"
        );
    }
    // Scenario 5: All Tab

    @When("the user selects the All tab")
    public void selectAllTab() {

        searchResultsPage.clickAllTab();
    }

    @Then("the expected hotel and holiday results should be displayed")
    public void verifyAllResults() {

        String expectedFirst =
                JsonDataReader.get("expectedResults.all.firstResult");

        String expectedSecond =
                JsonDataReader.get("expectedResults.all.secondResult");

        String actualFirst =
                searchResultsPage.getFirstResultName();

        String actualSecond =
                searchResultsPage.getSecondResultName();

        assertEquals(
                expectedFirst,
                actualFirst.trim(),
                "First result should be a hotel"
        );

        assertEquals(
                expectedSecond,
                actualSecond.trim(),
                "Second result should be a holiday"
        );
    }

}