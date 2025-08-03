Feature: Add book to the cart

  Scenario: User add book to the cart
    Given user accesses the e-commerce website
    When they navigate to the books section
    And adds the first book to the cart
    Then the book should appear in the shopping cart
