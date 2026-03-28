Feature: login

Background:
  Given user navigates to the login screen

Scenario: Login using valid credentials
  When user enters valid UN "standard_user"
  And user enters valid pwd
  And user clicks on login button
  Then user should be logged in

Scenario: Try to login using invalid credentials
  When user enters valid UN "standard_user"
  And user enters invalid pwd
  And user clicks on login button
  Then user error message should be shown