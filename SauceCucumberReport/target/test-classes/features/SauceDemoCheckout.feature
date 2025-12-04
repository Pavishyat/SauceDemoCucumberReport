
Feature: Sauce Demo E-commerce Checkout Workflow

  Background: User is on the login page
    Given the user is on the Sauce Demo login page

  Scenario: Successful login, add item, complete checkout, and logout
    When the user logs in with a standard user account
    And the user adds the "Sauce Labs Backpack" to the cart
    And the user navigates to the cart page
    And the user proceeds to checkout
    And the user enters checkout information as "John", "Doe", and "12345"
    And the user finishes the purchase
    Then the user should see the checkout complete message
    And the user logs out from the application
    And the user is successfully logged out
