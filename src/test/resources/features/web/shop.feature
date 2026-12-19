@web @regression
Feature: SauceDemo shopping
  Scenario: Login and add a backpack
    When I sign in as "valid"
    Then the inventory is displayed
    When I add the backpack
    Then the cart contains a backpack
  Scenario Outline: Invalid login
    When I sign in as "<user>"
    Then the login error is displayed
    Examples:
      | user |
      | invalid |
      | locked_out_user |
