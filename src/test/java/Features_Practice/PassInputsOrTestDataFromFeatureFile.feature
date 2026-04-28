Feature: Login to Application
  Scenario:S4-login with valid data
    Given Open Browser
    When User Enter Username as "XYZ"
    And  User Enter Password as "Abc"
    And User Click on login button
    Then Home Page SHould be Visible With "Swag Lab" Logo Text