Feature: Test Coverage Analyser
  As a project maintainer
  I want to analyse coverage for new requirements
  So that I can understand impacted tests and export the results
    

  Scenario: Analysis stays disabled when both required fields are empty
    Given the Test Coverage Analyser page is ready
    Then the page shows the analyser title, ready status, and required fields
    When both required fields are cleared
    Then the Analyse Coverage button is disabled

  Scenario: Analysis stays disabled when only the feature path is entered
    Given the Test Coverage Analyser page is ready
    When only the feature files path is entered
    Then the Analyse Coverage button is disabled

  Scenario: Analysis stays disabled when only the requirement is entered
    Given the Test Coverage Analyser page is ready
    When only the requirement is entered
    Then the Analyse Coverage button is disabled

  Scenario: Clearing either required field disables analysis again
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    Then the Analyse Coverage button is enabled
    When the requirement is cleared
    Then the Analyse Coverage button is disabled
    When the requirement is restored and the feature path is cleared
    Then the Analyse Coverage button is disabled

  Scenario: Analysis becomes enabled when both required fields are populated
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    Then the Analyse Coverage button is enabled

  Scenario: Navigate to the Impacted Tests tab after analysis
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    And the coverage analysis is submitted
    Then the analysis result sections are displayed
    When the "Impacted Tests" result tab is opened
    Then the "Impacted Tests" result tab is active

  Scenario: Navigate to the Suggested Scenarios tab after analysis
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    And the coverage analysis is submitted
    Then the analysis result sections are displayed
    When the "Suggested Scenarios" result tab is opened
    Then the "Suggested Scenarios" result tab is active

  Scenario: Export JSON after analysis
    Given the Test Coverage Analyser page is ready
    When both required fields are populated
    And the coverage analysis is submitted
    Then the analysis result sections are displayed
    And the Export JSON button is clickable
    When the JSON report is exported
    Then a non-empty JSON report is downloaded
