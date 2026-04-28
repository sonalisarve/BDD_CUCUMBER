Feature: Login feature with scenario outline
  Scenario Outline:login to application
    Given user is at signup page
    When user enter "<Name>" inside the form
    And user enters age as <Age>
    And user confirms gender as "<Gender>"
    Then user gets created
    Examples:
      | Name| Age| Gender|
      |Sonali| 26|Female |
      | Sanvi| 4 | Female|
      | Anurag| 23| male |
      |Omika| 11  | Female|
      |Sapna|35   |Female |