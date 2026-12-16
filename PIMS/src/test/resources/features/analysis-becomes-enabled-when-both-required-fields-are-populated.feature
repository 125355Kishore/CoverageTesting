Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Analysis becomes enabled when both required fields are populated
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    Then the Analyse Coverage button is enabled
