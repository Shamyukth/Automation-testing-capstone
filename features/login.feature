Feature: User Login
@test
  Scenario Outline: Login with valid credentials
    Given the user is on the login page with valid credentials
    When the user enters valid "<email>" and "<password>"
    And clicks the Login button with valid credentials
    Then the system redirect to the home page "<name>"

    Examples:
      |email             |password|
      |sshamaha@gmail.com |admin123|
      |mahajaya@gmail.com|admin123|

@test
  Scenario Outline: Login with invalid credentials
    Given the user is on the login page with invalid credentials
    When the user enters invalid "<email>" and "<password>"
    And clicks the Login button with invalid credentials
    Then the system should display an error message "<name>"

    Examples:
      |email                  |password   |
      |wrong.user@test.com    |Password123|
      |john.doe@test.com      |WrongPass! |
