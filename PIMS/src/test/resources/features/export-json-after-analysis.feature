Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Export JSON after analysis
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    And the coverage analysis is submitted
    Then the analysis result sections are displayed
    And the Export JSON button is clickable
    When the JSON report is exported
    Then a non-empty JSON report is downloaded
