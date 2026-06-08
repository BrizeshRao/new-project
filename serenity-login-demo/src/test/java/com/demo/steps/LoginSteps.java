package com.demo.steps;

import com.demo.pages.LoggedInPage;
import com.demo.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.annotations.Steps;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    // Serenity injects page objects automatically via @Steps or direct field injection
    LoginPage    loginPage;
    LoggedInPage loggedInPage;

    // ── Given ────────────────────────────────────────────────────────────────

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.openLoginPage();
    }

    // ── When ─────────────────────────────────────────────────────────────────

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("I click the Login button")
    public void iClickTheLoginButton() {
        loginPage.clickLogin();
    }

    // ── Then ─────────────────────────────────────────────────────────────────

    @Then("I should be redirected to the logged-in page")
    public void iShouldBeRedirectedToTheLoggedInPage() {
        String heading = loggedInPage.getHeadingText();
        Serenity.recordReportData().withTitle("Page heading").andContents(heading);
        assertThat(heading)
                .as("Expected the logged-in page heading")
                .containsIgnoringCase("Logged In");
    }

    @And("I should see the message {string}")
    public void iShouldSeeTheMessage(String expectedText) {
        String actual = loggedInPage.getSuccessMessageText();
        Serenity.recordReportData().withTitle("Success message").andContents(actual);
        assertThat(actual)
                .as("Success message on logged-in page")
                .contains(expectedText);
    }

    @Then("I should see the error message {string}")
    public void iShouldSeeTheErrorMessage(String expectedError) {
        String actual = loginPage.getErrorMessageText();
        Serenity.recordReportData().withTitle("Error message").andContents(actual);
        assertThat(actual)
                .as("Error message on login page")
                .contains(expectedError);
    }
}
