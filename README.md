# API Automation with Cucumber BDD & JUnit (2025-stack)

Small Maven project that shows **live API automation** using:

- Cucumber JVM `7.32.0`
- JUnit 5 (Jupiter) `5.14.1`
- Cucumber JUnit Platform Engine
- REST Assured `5.5.6`
- JUnit Platform Suite runner
- Java 17

The test hits a real public API: https://jsonplaceholder.typicode.com

## How to run

```bash
# From the project root:
mvn -q test
```

Or open the project in IntelliJ / VS Code and run the `RunCucumberTest` class as a JUnit test.

## What it does

Feature file: `src/test/resources/features/user_api.feature`

```gherkin
Scenario: Get an existing user by id
  Given the API base url is "https://jsonplaceholder.typicode.com"
  When I GET "/users/1"
  Then the response status should be 200
  And the response should contain "Leanne Graham"
```

Step code: `UserApiSteps.java` (under `com.example.api.steps`) uses REST Assured
to send the HTTP request and JUnit assertions to validate the response.
# api-bdd-cucumber
