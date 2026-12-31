# Day 4 | Student Lab | Slide 61 | Target: https://demoqa.com/text-box
@smokefeature1
Feature: DemoQA Text Box Form

  @smoke @regression @test1 @e2etesting
  Scenario: Submitting valid details displays name and email output
    Given the user is on the DemoQA text box page
    When the user fills in "Aarav Sharma", "aarav@example.com", "Pune", and "Hinjawadi"
    And the user submits the text box form
    Then the text box output name should contain "Aarav Sharma"
    And the text box output email should contain "aarav@example.com"

  @smoke @regression @test2 @e2etesting
  Scenario: Submitting valid details displays name and email output
    Given the user is on the DemoQA text box page
    When the user fills in "Aarav Sharma", "aarav@example.com", "Pune", and "Hinjawadi"
    And the user submits the text box form
    Then the text box output name should contain "Aarav Sharma"
    And the text box output email should contain "aarav@example.com"
