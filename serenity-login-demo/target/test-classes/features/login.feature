@login
Feature: Practice Test Automation Login

  As a user of practicetestautomation.com
  I want to log in with valid credentials
  So that I can access the secure area

  Background:
    Given I am on the login page

  @positive
  Scenario: Successful login with valid credentials
    When I enter username "student" and password "Password123"
    And I click the Login button
    Then I should be redirected to the logged-in page
    And I should see the message "Congratulations"

  @negative
  Scenario: Login fails with an invalid username
    When I enter username "wrongUser" and password "Password123"
    And I click the Login button
    Then I should see the error message "Your username is invalid!"

  @negative
  Scenario: Login fails with an invalid password
    When I enter username "student" and password "wrongPassword"
    And I click the Login button
    Then I should see the error message "Your password is invalid!"
