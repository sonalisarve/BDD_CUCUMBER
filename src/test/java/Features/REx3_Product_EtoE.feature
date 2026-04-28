Feature: products feature
  Background:
    Given user is on swag lab login
    When user enter username on swaglab login page "standard_user"
    And wait for 2 seconds
    And user enter password on swaglab login page "secret_sauce"
    And wait for 3 seconds
    And user click on login button on swaglab login page
    And wait for 3 seconds
    @productEtoE
    Scenario: TC-6 verify user should be able to order the product
      When user click on back Pack products add to cart btn
      And wait for 5 seconds
      And user click on cartlink
      And wait for 10 seconds
      And user click on checkout btn
      And wait for 2 seconds
      And user enter FN as "abc"
      And wait for 2 seconds
      And user enter LN as "xyz"
      And wait for 2 seconds
      And user enter zip code as "1111"
      And wait for 2 seconds
      And user click on continue button
      And wait for 2 seconds
      And user click on finish button
      And wait for 2 seconds
      Then order success msg should be visible with message "Thank you for your order!"
