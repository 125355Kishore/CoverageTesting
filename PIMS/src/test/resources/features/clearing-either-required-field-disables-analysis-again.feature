Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results

  Scenario: Clearing either required field disables analysis again
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    Then the Analyse Coverage button is enabled
    When the requirement is cleared
    Then the Analyse Coverage button is disabled
    When the requirement is restored and the feature path is cleared
    Then the Analyse Coverage button is disabled
