Feature: Login feature with scenario outline

   Scenario Outline: login to application
     Given user is at signup page

     When  user enters "<Name>" inside form
     And user enters age as <Age>
     And user confirms gender as "<Gender>"
     Then user gets created
     Examples:
       |Name|Age|Gender|
       |Sapna| 35 |Female |
       |Sonali| 26 |Female |
       | Sanvi| 4 | Female|
       | Anurag| 23 | male |
       |Omika  | 11 | Female|

  Scenario: login to application
      Given user is at signup page
      When user enters "Sonali" inside form
      And user enters age as 25
      And user confirms gender as "female"
      Then user gets created
