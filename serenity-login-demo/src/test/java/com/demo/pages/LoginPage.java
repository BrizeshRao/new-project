package com.demo.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object for https://practicetestautomation.com/practice-test-login/
 */
public class LoginPage extends PageObject {

    private static final String LOGIN_URL =
            "https://practicetestautomation.com/practice-test-login/";

    @FindBy(id = "username")
    private WebElementFacade usernameField;

    @FindBy(id = "password")
    private WebElementFacade passwordField;

    @FindBy(id = "submit")
    private WebElementFacade loginButton;

    @FindBy(id = "error")
    private WebElementFacade errorMessage;

    // ── Navigation ──────────────────────────────────────────────────────────

    public void openLoginPage() {
        openAt(LOGIN_URL);
    }

    // ── Actions ─────────────────────────────────────────────────────────────

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.type(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.type(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    // ── Getters ─────────────────────────────────────────────────────────────

    public String getErrorMessageText() {
        errorMessage.waitUntilVisible();
        return errorMessage.getText().trim();
    }
}
