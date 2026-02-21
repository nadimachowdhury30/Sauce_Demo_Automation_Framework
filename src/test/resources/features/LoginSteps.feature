Feature: Login Smoke Tests
  As a returning customer
  I want to log in to my account
  So that I can access my profile and orders


  @smoke
  Scenario: Login page should load successfully
    Given the user is on the home page
    When the user clicks on "Login"
    Then login page should be visible
  @smoke
  Scenario: User should be able to log in with valid credentials
    Given the user is on the login page
    When the user enters valid login credentials
    And clicks the Sign in button
    Then the user should be logged in successfully
  @smoke
  Scenario: User should be able to log out
    Given the user is logged in
    When the user clicks the Logout link
    Then the user should be redirected to the login page