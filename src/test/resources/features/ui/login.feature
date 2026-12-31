# Day 4 | Code Step 18 | Slide 53 | Target: https://demoqa.com/login
@smokefeature2
Feature: DemoQA Book Store Login

  @smoke
  Scenario Outline: Invalid login shows validation message
    Given the user is on the DemoQA login page
    When the user logs in with "<username>" and "<password>"
    Then the login error "<message>" should be visible

    Examples:
      | username  | password   | message                       |
      | wrongUser | WrongPass! | Invalid username or password! |
      | fake123   | Test@1234  | Invalid username or password! |
