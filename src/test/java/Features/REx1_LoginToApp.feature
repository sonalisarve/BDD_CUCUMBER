Feature: login functionality
    Scenario: TC-1 Login with valid credentials
      Given user is on swag lab login
      When user enter username on swaglab login page "standard_user"
      And user enter password on swaglab login page "secret_sauce"
      And user click on login button on swaglab login page
      Then homepage visible with logo text "Swag Labs"

    Scenario: TC-2 login with invalid credentials
      Given user is on swag lab login
      When user enter username on swaglab login page "standard_user"
      And user enter password on swaglab login page "xyz"
      And user click on login button on swaglab login page
      Then login failed error message should be visible with  message "Epic sadface: Username and password do not match any user in this service"