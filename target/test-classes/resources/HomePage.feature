@home

Feature: Home Page Functionality

Background:
  Given User is logged into the application

Scenario: Sort products by Price (Low to High)
  When User selects sort option
  Then Products should be sorted by lowest price first

Scenario: Open side menu
  When User clicks on menu button
  Then Side menu should be displayed

Scenario: Logout from application
  When User clicks on menu button
  And User clicks on logout link
  Then User should be redirected to login page