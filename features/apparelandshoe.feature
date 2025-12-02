Feature: Apparel-shoes Category Purchase
@test1
  Scenario: Buy Apparel or Shoes
    Given the user is on the Apparel-shoes page
    When the user selects a product and adds it to the cart
    And proceeds to checkout with billing and payment details
    Then the order is confirmed successfully "name"
