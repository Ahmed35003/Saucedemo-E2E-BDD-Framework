package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * P01_Login — Page Object for the Saucedemo Login Page.
 * Contains all locators and action methods related to user authentication.
 */
public class P01_Login {

    // ------------------------------------------------------------------
    // WebDriver instance injected via constructor
    // ------------------------------------------------------------------
    private final WebDriver driver;

    public P01_Login(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------------------------------------
    // Locators — All WebElements defined as By locators at the top of class
    // ------------------------------------------------------------------
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("[data-test='error']");

    // ------------------------------------------------------------------
    // Action Methods — Highly descriptive method names
    // ------------------------------------------------------------------

    /**
     * Enters the given username into the username input field.
     *
     * @param username the username to type
     */
    public void enterUsername(String username) {
        driver.findElement(usernameField).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    /**
     * Enters the given password into the password input field.
     *
     * @param password the password to type
     */
    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    /**
     * Clicks the Login button to submit credentials.
     */
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    /**
     * Retrieves the visible error message text displayed after a failed login attempt.
     *
     * @return the error message string
     */
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
