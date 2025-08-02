Feature: Login Functionality

  Background:

    Scenario: TC101 Verify that valid user can navigate to the Home page

        Given User is on the login page
        When user enter user name
        When user enter password
        When user click on login button
        Then verify that user should be able to navigate to the Home page

  @smoke
Scenario: TC102 Verify that invalid user should not navigate to HP
  Given User is on the login page
  When user enter invalid user name
  When user enter invalid password
  When user click on login button
  Then verify that user should not be able to navigate to the Home page
