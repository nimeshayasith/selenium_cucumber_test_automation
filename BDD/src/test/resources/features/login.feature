Feature: Login Functionality
  As a user
  I want to login to the application
  So that I can access my account

  Background:
    Given User is on the login page

  Scenario: Successful login with valid credentials
    When User enters username "testuser@example.com"
    And User enters password "Test@123"
    And User clicks on login button
    Then User should be redirected to dashboard
    And User should see welcome message

  Scenario: Login with invalid credentials
    When User enters username "invalid@example.com"
    And User enters password "wrong123"
    And User clicks on login button
    Then User should see error message "Invalid credentials"

  Scenario Outline: Login with multiple users
    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks on login button
    Then User should see "<result>"

    Examples:
      | username              | password   | result              |
      | valid@example.com     | Valid@123  | Dashboard           |
      | invalid@example.com   | Invalid123 | Invalid credentials |
      | empty@example.com     |            | Password required   |