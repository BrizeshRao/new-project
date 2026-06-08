package com.demo.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

/**
 * Page Object for the page shown after a successful login.
 */
public class LoggedInPage extends PageObject {

    @FindBy(css = "h1")
    private WebElementFacade heading;

    @FindBy(css = ".post-content p")
    private WebElementFacade successMessage;

    @FindBy(linkText = "Log out")
    private WebElementFacade logoutLink;

    // ── Getters ─────────────────────────────────────────────────────────────

    public String getHeadingText() {
        heading.waitUntilVisible();
        return heading.getText().trim();
    }

    public String getSuccessMessageText() {
        successMessage.waitUntilVisible();
        return successMessage.getText().trim();
    }

    public boolean isLogoutLinkVisible() {
        return logoutLink.isVisible();
    }
}
