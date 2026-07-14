Feature: Greeting page
  As a visitor
  I want to enter my name and be greeted
  So that the page feels welcoming

  Scenario: Greeting a visitor by name
    Given I open the greeting page
    When I enter the name "Ada"
    And I click the greet button
    Then I should see the greeting "Hello, Ada!"

  Scenario: A different visitor is greeted too
    Given I open the greeting page
    When I enter the name "Grace"
    And I click the greet button
    Then I should see the greeting "Hello, Grace!"
