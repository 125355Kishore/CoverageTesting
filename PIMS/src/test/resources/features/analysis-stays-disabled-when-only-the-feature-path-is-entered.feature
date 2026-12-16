Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Analysis stays disabled when only the feature path is entered
    Given the Test Coverage Analyser page is ready
    When only the feature files path is entered
    Then the Analyse Coverage button is disabled
