package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * P04_Checkout — Page Object for the Saucedemo Checkout flow.
 * Covers three pages: Checkout Step One (Info), Checkout Step Two (Overview),
 * and Checkout Complete.
 *
 * Contains locators and action methods for filling checkout info,
 * verifying order summary, and completing the order.
 *
 * All WebElements are defined as By locators at the top of the class.
 * Every method uses explicit waits (WebDriverWait) — no Thread.sleep().
 */
public class P04_Checkout {

    // ------------------------------------------------------------------
    // WebDriver instance injected via constructor
    // ------------------------------------------------------------------
    private final WebDriver driver;

    public P04_Checkout(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------------------------------------
    // Locators — All WebElements defined as By locators at the top of class
    // ------------------------------------------------------------------

    // --- Checkout Step One: Your Information ---
    private final By checkoutStepOneTitle = By.cssSelector(".title");
    private final By firstNameField       = By.id("first-name");
    private final By lastNameField        = By.id("last-name");
    private final By postalCodeField      = By.id("postal-code");
    private final By continueButton       = By.id("continue");

    // --- Checkout Step Two: Overview ---
    private final By checkoutStepTwoTitle = By.cssSelector(".title");
    private final By overviewItemNames    = By.cssSelector(".cart_item .inventory_item_name");
    private final By overviewItemPrices   = By.cssSelector(".cart_item .inventory_item_price");
    private final By subtotalLabel        = By.cssSelector(".summary_subtotal_label");
    private final By taxLabel             = By.cssSelector(".summary_tax_label");
    private final By totalLabel           = By.cssSelector(".summary_total_label");
    private final By finishButton         = By.id("finish");

    // --- Checkout Complete ---
    private final By completeHeader       = By.cssSelector(".complete-header");
    private final By completeText         = By.cssSelector(".complete-text");
    private final By backToProductsButton = By.id("back-to-products");

    // ------------------------------------------------------------------
    // Action Methods — Checkout Step One (Your Information)
    // ------------------------------------------------------------------

    /**
     * Waits for the Checkout Step One page to load and returns the page title.
     *
     * @return the page title text (e.g. "Checkout: Your Information")
     */
    public String getCheckoutStepOneTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutStepOneTitle));
        return driver.findElement(checkoutStepOneTitle).getText();
    }

    /**
     * Fills in the checkout information fields: first name, last name, and zip/postal code.
     * Uses explicit wait to ensure fields are interactable before sending keys.
     *
     * @param firstName  the customer's first name
     * @param lastName   the customer's last name
     * @param postalCode the customer's zip/postal code
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);

        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);

        driver.findElement(postalCodeField).clear();
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    /**
     * Clicks the "Continue" button on the Checkout Step One page to proceed to the overview.
     */
    public void clickContinueButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        driver.findElement(continueButton).click();
    }

    // ------------------------------------------------------------------
    // Action Methods — Checkout Step Two (Overview)
    // ------------------------------------------------------------------

    /**
     * Waits for the Checkout Overview page to load and returns the page title.
     *
     * @return the page title text (e.g. "Checkout: Overview")
     */
    public String getCheckoutOverviewTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutStepTwoTitle));
        return driver.findElement(checkoutStepTwoTitle).getText();
    }

    /**
     * Retrieves a list of all product names displayed on the checkout overview page.
     *
     * @return list of product name strings
     */
    public List<String> getOverviewItemNames() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(overviewItemNames));
        List<WebElement> items = driver.findElements(overviewItemNames);
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText());
        }
        return names;
    }

    /**
     * Retrieves a list of all product prices displayed on the checkout overview page.
     *
     * @return list of price strings (e.g. "$29.99")
     */
    public List<String> getOverviewItemPrices() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(overviewItemPrices));
        List<WebElement> prices = driver.findElements(overviewItemPrices);
        List<String> priceTexts = new ArrayList<>();
        for (WebElement price : prices) {
            priceTexts.add(price.getText());
        }
        return priceTexts;
    }

    /**
     * Retrieves the subtotal amount text from the overview page (e.g. "Item total: $29.99").
     *
     * @return the subtotal label text
     */
    public String getSubtotalText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLabel));
        return driver.findElement(subtotalLabel).getText();
    }

    /**
     * Retrieves the tax amount text from the overview page (e.g. "Tax: $2.40").
     *
     * @return the tax label text
     */
    public String getTaxText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel));
        return driver.findElement(taxLabel).getText();
    }

    /**
     * Retrieves the total amount text from the overview page (e.g. "Total: $32.39").
     *
     * @return the total label text
     */
    public String getTotalText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel));
        return driver.findElement(totalLabel).getText();
    }

    /**
     * Clicks the "Finish" button on the Checkout Overview page to complete the order.
     */
    public void clickFinishButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(finishButton));
        driver.findElement(finishButton).click();
    }

    // ------------------------------------------------------------------
    // Action Methods — Checkout Complete
    // ------------------------------------------------------------------

    /**
     * Waits for the Checkout Complete page to load and returns the success header message.
     *
     * @return the completion header text (e.g. "Thank you for your order!")
     */
    public String getCompleteHeaderMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader));
        return driver.findElement(completeHeader).getText();
    }

    /**
     * Retrieves the descriptive text below the success header on the completion page.
     *
     * @return the complete description text
     */
    public String getCompleteDescriptionText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(completeText));
        return driver.findElement(completeText).getText();
    }
}
