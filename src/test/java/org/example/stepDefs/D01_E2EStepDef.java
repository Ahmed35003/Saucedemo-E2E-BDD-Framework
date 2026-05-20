package org.example.stepDefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Step;
import org.example.pages.P01_Login;
import org.example.pages.P02_Products;
import org.example.pages.P03_Cart;
import org.example.pages.P04_Checkout;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * D01_E2EStepDef — Step Definition class that wires Gherkin steps to Page Object actions.
 * Covers two scenarios:
 *   1. Full E2E purchase flow (Scenario Outline with standard_user and problem_user)
 *   2. Negative login test for locked_out_user
 *
 * Every major step includes hard JUnit assertions (assertEquals / assertTrue).
 * Every method is annotated with @Step for detailed Allure report tracking.
 * No Thread.sleep() is used — only explicit waits via WebDriverWait.
 */
public class D01_E2EStepDef {

    // ------------------------------------------------------------------
    // Page Object instances — one per page
    // ------------------------------------------------------------------
    private final P01_Login    loginPage    = new P01_Login(Hooks.getDriver());
    private final P02_Products productsPage = new P02_Products(Hooks.getDriver());
    private final P03_Cart     cartPage     = new P03_Cart(Hooks.getDriver());
    private final P04_Checkout checkoutPage = new P04_Checkout(Hooks.getDriver());

    // ------------------------------------------------------------------
    // Shared state — used to pass data between steps within a scenario
    // ------------------------------------------------------------------
    private String expectedProductName;
    private String expectedItemPrice;

    // ==================================================================
    // SHARED STEPS (used by both Scenario Outline and Negative Scenario)
    // ==================================================================

    /**
     * Navigates to the Saucedemo login page and verifies the URL.
     * This is a shared step used by both the E2E flow and the negative login test.
     */
    @Step("Navigate to the Saucedemo login page and verify URL")
    @Given("user navigates to the Saucedemo login page")
    public void userNavigatesToTheSaucedemoLoginPage() {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("saucedemo.com"));
        String currentUrl = Hooks.getDriver().getCurrentUrl();
        assertTrue(currentUrl.contains("saucedemo.com"),
                "User should be on the Saucedemo login page, but URL was: " + currentUrl);
    }

    /**
     * Enters the given credentials and clicks the login button.
     *
     * @param username the username to authenticate with
     * @param password the password to authenticate with
     */
    @Step("Login with username: '{0}' and password: '{1}'")
    @When("user logs in with {string} and {string}")
    public void userLogsInWithAnd(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }

    // ==================================================================
    // SCENARIO 1: Full E2E Purchase Flow Steps
    // ==================================================================

    /**
     * Verifies that the user successfully logged in by checking the URL
     * contains 'inventory' and the products page title is displayed.
     */
    @Step("Verify successful login — assert URL contains 'inventory' and page title is 'Products'")
    @Then("user is successfully logged in and lands on the products page")
    public void userIsSuccessfullyLoggedInAndLandsOnTheProductsPage() {
        // Assert the URL changed from login to inventory after successful login
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));
        String currentUrl = Hooks.getDriver().getCurrentUrl();
        assertTrue(currentUrl.contains("inventory"),
                "URL should contain 'inventory' after login, but was: " + currentUrl);

        // Assert the products page title is displayed correctly
        String pageTitle = productsPage.getProductPageTitle();
        assertEquals("Products", pageTitle,
                "Products page title should be 'Products', but was: " + pageTitle);
    }

    /**
     * Adds the specified item to the cart and asserts the badge count becomes "1".
     *
     * @param itemName the exact product name to add (e.g. "Sauce Labs Backpack")
     */
    @Step("Add item '{0}' to the cart and assert badge count is '1'")
    @And("user adds {string} to the cart")
    public void userAddsToTheCart(String itemName) {
        // Store the expected product name for later verification in the cart and checkout
        expectedProductName = itemName;

        productsPage.addSpecificItemToCart(itemName);

        // Assert the cart badge count is "1" after adding the item
        String badgeCount = productsPage.getCartBadgeCount();
        assertEquals("1", badgeCount,
                "Cart badge count should be '1' after adding one item, but was: " + badgeCount);
    }

    /**
     * Verifies the cart badge count matches the expected value.
     *
     * @param expectedCount the expected badge count string (e.g. "1")
     */
    @Step("Verify the cart badge count equals '{0}'")
    @Then("the cart badge count should be {string}")
    public void theCartBadgeCountShouldBe(String expectedCount) {
        String actualCount = productsPage.getCartBadgeCount();
        assertEquals(expectedCount, actualCount,
                "Cart badge count should be '" + expectedCount + "', but was: " + actualCount);
    }

    /**
     * Clicks the cart icon, navigates to the cart page, and verifies:
     * - The cart page title is "Your Cart"
     * - The cart contains at least one item
     * - The added product name matches the expected product name
     * Also stores the item price for later checkout overview verification.
     */
    @Step("Click cart icon and verify the added item is present in the cart")
    @And("user clicks the cart icon and verifies the added item")
    public void userClicksTheCartIconAndVerifiesTheAddedItem() {
        // Navigate to the cart page
        productsPage.clickCartIcon();

        // Assert we are on the cart page by checking the page title
        String cartTitle = cartPage.getCartPageTitle();
        assertEquals("Your Cart", cartTitle,
                "Cart page title should be 'Your Cart', but was: " + cartTitle);

        // Assert the cart contains at least one item
        List<String> cartItems = cartPage.getCartItemNames();
        assertTrue(cartItems.size() >= 1,
                "Cart should contain at least one item, but found: " + cartItems.size());

        // Assert the product name in the cart matches the one we added
        boolean itemFound = false;
        for (String name : cartItems) {
            if (name.equals(expectedProductName)) {
                itemFound = true;
                break;
            }
        }
        assertTrue(itemFound,
                "The cart should contain '" + expectedProductName + "', but items were: " + cartItems);

        // Store the expected item price for checkout overview verification
        List<String> prices = cartPage.getCartItemPrices();
        if (!prices.isEmpty()) {
            expectedItemPrice = prices.get(0);
        }
    }

    /**
     * Proceeds through checkout by clicking the checkout button, verifying
     * the Checkout Step One page, filling in customer information,
     * and clicking Continue to reach the Overview page.
     *
     * @param firstName  the customer's first name
     * @param lastName   the customer's last name
     * @param zipCode    the customer's zip/postal code
     */
    @Step("Proceed to checkout with First Name: '{0}', Last Name: '{1}', Zip Code: '{2}'")
    @When("user proceeds to checkout with {string} {string} {string}")
    public void userProceedsToCheckoutWith(String firstName, String lastName, String zipCode) {
        // Click the checkout button on the cart page
        cartPage.clickCheckoutButton();

        // Assert we are on Checkout Step One by checking the page title
        String stepOneTitle = checkoutPage.getCheckoutStepOneTitle();
        assertEquals("Checkout: Your Information", stepOneTitle,
                "Checkout page title should be 'Checkout: Your Information', but was: " + stepOneTitle);

        // Fill in the checkout information
        checkoutPage.fillCheckoutInformation(firstName, lastName, zipCode);

        // Proceed to the checkout overview by clicking Continue
        checkoutPage.clickContinueButton();
    }

    /**
     * Verifies the checkout overview page displays the correct:
     * - Page title ("Checkout: Overview")
     * - Product name matching the added item
     * - Item price matching the cart price
     * - Subtotal containing the item price
     * - Tax and Total labels
     */
    @Step("Verify the item name and total amount on the checkout overview page")
    @Then("user verifies the item and total on the checkout overview page")
    public void userVerifiesTheItemAndTotalOnTheCheckoutOverviewPage() {
        // Wait for the URL to change from checkout-step-one to checkout-step-two
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));

        // Assert we are on the Checkout Overview page
        String overviewTitle = checkoutPage.getCheckoutOverviewTitle();
        assertEquals("Checkout: Overview", overviewTitle,
                "Overview page title should be 'Checkout: Overview', but was: " + overviewTitle);

        // Assert the product name on the overview matches the one we added
        List<String> overviewItems = checkoutPage.getOverviewItemNames();
        assertTrue(overviewItems.size() >= 1,
                "Overview should contain at least one item, but found: " + overviewItems.size());

        boolean itemFound = false;
        for (String name : overviewItems) {
            if (name.equals(expectedProductName)) {
                itemFound = true;
                break;
            }
        }
        assertTrue(itemFound,
                "Overview should contain '" + expectedProductName + "', but items were: " + overviewItems);

        // Assert the item price on the overview matches the price from the cart
        if (expectedItemPrice != null) {
            List<String> overviewPrices = checkoutPage.getOverviewItemPrices();
            assertTrue(overviewPrices.contains(expectedItemPrice),
                    "Overview price should contain '" + expectedItemPrice + "', but prices were: " + overviewPrices);
        }

        // Assert the subtotal text contains the expected item price
        String subtotalText = checkoutPage.getSubtotalText();
        assertTrue(subtotalText.contains(expectedItemPrice),
                "Subtotal text should contain the item price '" + expectedItemPrice + "', but was: " + subtotalText);

        // Assert the tax label is displayed (contains "Tax:")
        String taxText = checkoutPage.getTaxText();
        assertTrue(taxText.contains("Tax:"),
                "Tax label should contain 'Tax:', but was: " + taxText);

        // Assert the total label is displayed (contains "Total:")
        String totalText = checkoutPage.getTotalText();
        assertTrue(totalText.contains("Total:"),
                "Total label should contain 'Total:', but was: " + totalText);
    }

    /**
     * Clicks the Finish button on the Checkout Overview page to complete the order.
     */
    @Step("Click the Finish button to complete the order")
    @When("user finishes the order")
    public void userFinishesTheOrder() {
        checkoutPage.clickFinishButton();
    }

    /**
     * Verifies the order completion success message matches the expected text.
     *
     * @param expectedMessage the expected success message (e.g. "Thank you for your order!")
     */
    @Step("Verify the order success message: '{0}'")
    @Then("user verifies the {string} success message")
    public void userVerifiesTheSuccessMessage(String expectedMessage) {
        String actualMessage = checkoutPage.getCompleteHeaderMessage();
        assertEquals(expectedMessage, actualMessage,
                "Success message should be '" + expectedMessage + "', but was: " + actualMessage);
    }

    /**
     * Logs out by opening the burger menu, clicking the logout link,
     * and verifying the user is redirected back to the login page.
     */
    @Step("Logout via burger menu and verify redirect to login page")
    @And("user logs out successfully")
    public void userLogsOutSuccessfully() {
        // Open the burger menu
        productsPage.clickBurgerMenu();

        // Click the logout link
        productsPage.clickLogoutLink();

        // Assert the user is redirected back to the login page
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
        String currentUrl = Hooks.getDriver().getCurrentUrl();
        assertEquals("https://www.saucedemo.com/", currentUrl,
                "After logout, URL should be the login page, but was: " + currentUrl);
    }

    // ==================================================================
    // SCENARIO 2: Negative Login Test — Locked Out User
    // ==================================================================

    /**
     * Verifies that after a failed login attempt with a locked out user:
     * - The URL remains on the login page
     * - The specific error message is displayed
     *
     * @param expectedErrorMessage the expected error message text
     */
    @Step("Verify the login error message: '{0}'")
    @Then("user should see the error message {string}")
    public void userShouldSeeTheErrorMessage(String expectedErrorMessage) {
        // Wait for the error message to be visible and URL to stay on login
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));

        // Assert the URL did NOT change (user stayed on login page)
        String currentUrl = Hooks.getDriver().getCurrentUrl();
        assertEquals("https://www.saucedemo.com/", currentUrl,
                "Locked out user should remain on the login page, but URL was: " + currentUrl);

        // Assert the specific error message is displayed
        String actualErrorMessage = loginPage.getErrorMessage();
        assertEquals(expectedErrorMessage, actualErrorMessage,
                "Error message should be '" + expectedErrorMessage + "', but was: " + actualErrorMessage);
    }

    /**
     * Verifies that the checkout error message is displayed.
     * Used by the problem_user scenario to confirm Saucedemo's intentional bug.
     *
     * @param expectedError the expected error message text
     */
    @Step("Verify the checkout error message: '{0}'")
    @Then("user should see the checkout error {string}")
    public void userShouldSeeTheCheckoutError(String expectedError) {
        WebDriverWait wait = new WebDriverWait(Hooks.getDriver(), Duration.ofSeconds(10));
        By errorBox = By.cssSelector("[data-test='error']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorBox));
        String actualError = Hooks.getDriver().findElement(errorBox).getText();
        assertEquals(expectedError, actualError,
                "Checkout error should be '" + expectedError + "', but was: " + actualError);
    }
}
