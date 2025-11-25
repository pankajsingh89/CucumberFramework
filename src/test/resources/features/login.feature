Feature: Login Functionality

  Scenario Outline: Login with multiple credentials
    Given User is on login page
    When User enters "string" and "string"
    And clicks login
    Then User should be logged in successfully

  Examples:
    | username | password       |
    | student  | Password123  |
    | user1    | user123        |
