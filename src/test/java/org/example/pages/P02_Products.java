package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * P02_Products — Page Object for the Saucedemo Products (Inventory) Page.
 * Contains locators and action methods for browsing and adding items to the cart.
 */
public class P02_Products {

    // ------------------------------------------------------------------
    // WebDriver instance injected via constructor
    // ------------------------------------------------------------------
    private final WebDriver driver;

    public P02_Products(WebDriver driver) {
        this.driver = driver;
    }

    // ------------------------------------------------------------------
    // Locators — All WebElements defined as By locators at the top of class
    // ------------------------------------------------------------------
    private final By productTitle      = By.cssSelector(".title");
    private final By cartBadge         = By.cssSelector(".shopping_cart_badge");
    private final By cartIcon          = By.cssSelector(".shopping_cart_link");
    private final By burgerMenuButton  = By.id("react-burger-menu-btn");
    private final By logoutSidebarLink = By.id("logout_sidebar_link");

    // ------------------------------------------------------------------
    // Dynamic Locator Helper — builds the Add to Cart button locator by item name
    // Each button has a data-test attribute like "add-to-cart-sauce-labs-backpack"
    // ------------------------------------------------------------------

    /**
     * Builds a By locator for the "Add to cart" button of a specific product.
     * The data-test attribute format is: add-to-cart-{lowercase-name-with-hyphens}
     *
     * @param itemName the exact product name (e.g. "Sauce Labs Backpack")
     * @return the By locator for the Add to Cart button
     */
    private By addToCartButton(String itemName) {
        String id = "add-to-cart-" + itemName.toLowerCase().replace(" ", "-");
        return By.cssSelector("[data-test='" + id + "']");
    }

    // ------------------------------------------------------------------
    // Action Methods — Highly descriptive method names
    // ------------------------------------------------------------------

    /**
     * Waits for the products page to fully load and returns the page title.
     *
     * @return the products page title text (e.g. "Products")
     */
    public String getProductPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return driver.findElement(productTitle).getText();
    }

    /**
     * Clicks the "Add to cart" button for the specified product name.
     * Uses explicit wait to ensure the button is clickable before interacting.
     *
     * @param itemName the exact name of the product (e.g. "Sauce Labs Backpack")
     */
    public void addSpecificItemToCart(String itemName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By addToCartBtn = addToCartButton(itemName);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        driver.findElement(addToCartBtn).click();
    }

    /**
     * Retrieves the number displayed on the shopping cart badge.
     * Uses explicit wait until the badge text is present.
     *
     * @return the badge count as a string (e.g. "1")
     */
    public String getCartBadgeCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(cartBadge));
        return driver.findElement(cartBadge).getText();
    }

    /**
     * Clicks the shopping cart icon to navigate to the cart page.
     * Uses explicit wait to ensure the icon is clickable.
     */
    public void clickCartIcon() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        driver.findElement(cartIcon).click();
    }

    /**
     * Clicks the hamburger menu button (three lines icon) to open the sidebar.
     */
    public void clickBurgerMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenuButton));
        driver.findElement(burgerMenuButton).click();
    }

    /**
     * Clicks the "Logout" link inside the sidebar menu to log the user out.
     */
    public void clickLogoutLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(logoutSidebarLink));
        driver.findElement(logoutSidebarLink).click();
    }
}
