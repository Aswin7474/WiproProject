@mobile @regression
Feature: Android shopping journey
  Scenario: Browse, purchase and return to the catalog
    Then the Android catalog is displayed
    When I select the first Android product
    Then the Android product details are displayed
    When I add the Android product to the cart
    And I open the Android cart
    Then the Android cart contains a product
    When I proceed to Android checkout
    And I submit the demo Android login
    And I enter Android shipping details
    And I enter Android demo payment details
    And I place the Android demo order
    Then Android order completion is displayed
    When I continue Android shopping
    Then the Android catalog is displayed
