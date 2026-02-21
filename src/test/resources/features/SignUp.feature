Feature: Sign Up Functionality
  As a new user
  I want to create an account
  So that I can access my customer profile and order history

  @smoke
  Scenario: Verify Sign Up page loads successfully
    Given the user is on the Home page
    When the user navigates to the sign up page
    Then the Sign Up page should be displayed
    And all required fields should be visible

  @smoke
  Scenario: Verify mandatory field validation on Sign Up
    Given the user is on the Sign Up page
    When the user clicks the create button without entering any details
   Then validation messages should be displayed for all required fields

  @smoke
  Scenario: Verify successful account creation
    Given the user is on the Sign Up page
    When the user enters valid first name, last name, email, and password
    And the user clicks the "Create" button
    Then the account should be created successfully
   And the user should be redirected to the Account page