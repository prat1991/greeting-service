Feature: Greeting API (backend only)
  The REST endpoint should return the right JSON, with no browser involved

  Scenario: The API greets by name
    When I GET the greeting for "Ada"
    Then the response is OK
    And the JSON message is "Hello, Ada!"
