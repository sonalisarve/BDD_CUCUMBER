Feature: Login to application
  Scenario: S2-Login with valid test Credentials
    Given Open Browser
    When User Enter Username
    And User Enter Password
   And User Click on login button
    Then Home page should be visible

    Scenario: S-3 Login with invalid Credentials
      Given Open Browser
      When User Enter Username
      And User Enter invalid Password
      And User Click on login button
      Then error MSG should be visible