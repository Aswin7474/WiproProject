@api @regression
Feature: DummyJSON shopping API
  Scenario Outline: Shopping operations
    When API operation "<operation>" is requested
    Then the API status is <status>
    Examples:
      | operation       | status |
      | products        | 200 |
      | product         | 200 |
      | missing product | 404 |
      | search          | 200 |
      | categories      | 200 |
      | carts           | 200 |
      | cart            | 200 |
      | add             | 201 |
      | update          | 200 |
      | delete          | 200 |
      | invalid login   | 400 |
  Scenario: Product response schema
    When API operation "product" is requested
    Then the API status is 200
    And the product schema is valid
