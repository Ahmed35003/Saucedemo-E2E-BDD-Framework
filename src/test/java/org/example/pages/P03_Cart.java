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
 * P03_Cart — Page Object for the Saucedemo Cart Page.
 * Contains locators and action methods for verifying cart contents
 * and proceeding to checkout.
 *
 * All WebElements are defined as By locators at the top of the class.
 * Every method uses explicit waits (WebDriverWait) — no Thread.sleep().
 */
public class P03_Cart {

    // ------------------------------------------------------------------
    // WebDriver instance injected via constructor
    // ------------------------------------------------------------------
    private final WebDriver driver;

    public P03_Cart(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------------------------------------
    // Locators — All WebElements defined as By locators at the top of class
    // ------------------------------------------------------------------
    private final By cartPageTitle  = By.cssSelector(".title");
    private final By cartItemNames  = By.cssSelector(".cart_item .inventory_item_name");
    private final By cartItemPrices = By.cssSelector(".cart_item .inventory_item_price");
    private final By checkoutButton = By.id("checkout");

    // ------------------------------------------------------------------
    // Action Methods — Highly descriptive method names
    // ------------------------------------------------------------------

    /**
     * Waits for the cart page to fully load and returns the page title.
     *
     * @return the cart page title text (e.g. "Your Cart")
     */
    public String getCartPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageTitle));
        return driver.findElement(cartPageTitle).getText();
    }

    /**
     * Retrieves a list of all product names displayed in the cart.
     * Uses explicit wait to ensure cart items are loaded.
     *
     * @return list of product name strings
     */
    public List<String> getCartItemNames() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemNames));
        List<WebElement> items = driver.findElements(cartItemNames);
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.getText());
        }
        return names;
    }

    /**
     * Retrieves a list of all product prices displayed in the cart.
     *
     * @return list of price strings (e.g. "$29.99")
     */
    public List<String> getCartItemPrices() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItemPrices));
        List<WebElement> prices = driver.findElements(cartItemPrices);
        List<String> priceTexts = new ArrayList<>();
        for (WebElement price : prices) {
            priceTexts.add(price.getText());
        }
        return priceTexts;
    }

    /**
     * Clicks the "Checkout" button to proceed to the checkout information page.
     */
    public void clickCheckoutButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        driver.findElement(checkoutButton).click();
    }
}
