Feature: Authentication API

  Scenario: Create auth token successfully
    Given the user has valid username and password
    When the user sends POST request to create auth token
    Then the user verifies response status code should be 200
    And auth token should be generated
