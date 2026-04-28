Feature:Login to application

  Background:
    Given open browser
    When user enter username

  Scenario: S5-login with valid usernm
    And user enter password
    And user click on login button
    Then home page should be visible

  Scenario:  S6-login with invalid username
    And user enter wrong password
    And user click on login button
    Then error message should be displayed
