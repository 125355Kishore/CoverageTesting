Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Navigate to the Suggested Scenarios tab after analysis
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    And the coverage analysis is submitted
    Then the analysis result sections are displayed
    When the "Suggested Scenarios" result tab is opened
    Then the "Suggested Scenarios" result tab is active
