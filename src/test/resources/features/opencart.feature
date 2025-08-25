Feature: OpenCart Functional Tests

  Scenario: User Login
    Given the user opens the OpenCart homepage
    When the user navigates to My Account and clicks Login
    And the user enters valid credentials
    Then the user should see the My Account page heading

  Scenario: Product Search
    Given the user opens the OpenCart homepage
    When the user searches for product "MacBook"
    Then the product results should contain "MacBook"

  Scenario: Add Product to Cart
    Given the user opens the OpenCart homepage
    When the user searches for "iPhone"
    And the user adds "iPhone" to the cart
    Then a success message "Success: You have added iPhone to your shopping cart!" should appear
