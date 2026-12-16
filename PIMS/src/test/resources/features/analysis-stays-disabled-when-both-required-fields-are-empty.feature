Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Analysis stays disabled when both required fields are empty
    Given the Test Coverage Analyser page is ready
    Then the page shows the analyser title, ready status, and required fields
    When both required fields are cleared
    Then the Analyse Coverage button is disabled
