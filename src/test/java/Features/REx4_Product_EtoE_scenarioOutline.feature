Feature: products feature
  Background:
  Given user is on swag lab login
    When user enter username on swaglab login page "standard_user"
    And wait for 2 seconds
    When user enter password on swaglab login page "secret_sauce"
    And wait for 3 seconds
    When user click on login button on swaglab login page
    And wait for 3 seconds
    Scenario Outline: TC-7 verify user should be able to order the product
      When user click on back Pack products add to cart btn
      And wait for 3 seconds
      And user click on cartlink
      And wait for 3 seconds
      And user click on checkout btn
      And wait for 3 seconds
      And user enter FN as "<firstName>"
      And wait for 3 seconds
      And user enter LN as "<lastName>"
      And wait for 3 seconds
      And user enter zip code as "<zipCode>"
      And wait for 3 seconds
      And user click on continue button
      And wait for 3 seconds
      And user click on finish button
      And wait for 3 seconds
      Then order success msg should be visible with message "Thank you for your order!"
      Examples:
      | firstName | lastName | zipCode |
      | abc0      | xyz0     | 12340   |
      | abc1      | xyz1     | 12342   |
      | abc2      | xyz2     | 12344   |
      | abc3      | xyz3     | 12343   |
      | abc4      | xyz4     | 12344   |