Feature: User API - simple live example

  # This uses a real public API: https://jsonplaceholder.typicode.com
  # No auth, no headers, easy to demo from any machine.

  Scenario: Get an existing user by id
    Given the API base url is "https://jsonplaceholder.typicode.com"
    When I GET "/users/1"
    Then the response status should be 200
    And the response should contain "Leanne Graham"
