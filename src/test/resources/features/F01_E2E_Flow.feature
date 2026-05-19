@smoke
Feature: F01_E2E_Flow | Users can complete full purchase flow and verify login restrictions

  # -----------------------------------------------------------------------
  # Scenario 1: Full E2E Purchase Flow — Happy Path (standard_user only)
  # problem_user is intentionally excluded because Saucedemo injects
  # UI bugs for that account (fields not interactable, images scrambled).
  # -----------------------------------------------------------------------
  @smoke
  Scenario: Full E2E purchase flow with standard user
    Given user navigates to the Saucedemo login page
    When user logs in with "standard_user" and "secret_sauce"
    Then user is successfully logged in and lands on the products page
    And user adds "Sauce Labs Backpack" to the cart
    Then the cart badge count should be "1"
    And user clicks the cart icon and verifies the added item
    When user proceeds to checkout with "John" "Doe" "12345"
    Then user verifies the item and total on the checkout overview page
    When user finishes the order
    Then user verifies the "Thank you for your order!" success message
    And user logs out successfully

  # -----------------------------------------------------------------------
  # Scenario 2: Problem User — Verifies known Saucedemo bugs
  # The problem_user intentionally has broken checkout fields.
  # This scenario validates that the bug EXISTS (negative assertion).
  # -----------------------------------------------------------------------
  @smoke
  Scenario: Problem user cannot complete checkout due to intentionally broken fields
    Given user navigates to the Saucedemo login page
    When user logs in with "problem_user" and "secret_sauce"
    Then user is successfully logged in and lands on the products page
    And user adds "Sauce Labs Backpack" to the cart
    Then the cart badge count should be "1"
    And user clicks the cart icon and verifies the added item
    When user proceeds to checkout with "John" "Doe" "12345"
    Then user should see the checkout error "Error: Last Name is required"

  # -----------------------------------------------------------------------
  # Scenario 3: Negative Login Test — Locked Out User
  # -----------------------------------------------------------------------
  @negative
  @smoke
  Scenario: Locked out user cannot login
    Given user navigates to the Saucedemo login page
    When user logs in with "locked_out_user" and "secret_sauce"
    Then user should see the error message "Epic sadface: Sorry, this user has been locked out."