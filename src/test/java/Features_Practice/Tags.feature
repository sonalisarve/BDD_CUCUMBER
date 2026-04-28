@Regression
Feature: Place order feature
  Background:
    Given user should get logged in
    And user is at order page
    @SanityTest @Stability
    Scenario: S1- fetch currently placed order
      When user clicked on current order
      Then user should see currently placed orders
      @SmokeTest
      Scenario: S2-fetch previously placed order
        When user clicked on past order
        Then user should see previously placed orders
       @PerformanceTest
        Scenario: S3- fetch cancelled order
          When user clicked on cancel order
          Then user should see cancel order info

