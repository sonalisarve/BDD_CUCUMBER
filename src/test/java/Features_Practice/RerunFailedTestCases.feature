Feature: place order feature
  Background:
    Given user should get logged in
    And user is at order page
    Scenario: S1-fetch currently placed order
      When user clicked on past order
      Then user should see currently placed orders
      Scenario: S2-fetch previously placed orders
        When user clicked on past order
        Then user should see previously placed orders
        Scenario: S3- fetch cancelled order info
          When user clicked on cancel order
          Then user should see cancel order info
