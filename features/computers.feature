Feature: Computers Category Purchase
@test2
  Scenario: Buy a Desktop
    Given the user is on the Computers page for desktop
    When the user clicks Desktops and adds a product to the cart
    And proceeds to checkout with billing and payment details for desktop
    Then the order is confirmed successfully for desktop "<name>"

  Scenario: Buy a Notebook
    Given the user is on the Computers page for notebook
    When the user clicks Notebooks and adds a product to the cart
    And proceeds to checkout with billing and payment details for notebook
    Then the order is confirmed successfully for notebook "<name>"
@test3
  Scenario: Buy an Accessory
    Given the user is on the Computers page for accessories
    When the user clicks Accessories and adds a product to the cart
    And proceeds to checkout with billing and payment details for accessories
    Then the order is confirmed successfully for accessories "<name>"
