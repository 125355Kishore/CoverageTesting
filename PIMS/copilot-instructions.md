# Copilot instructions for this repository

## Overview
- This repository contains a Selenium + Java + Cucumber  automation framework for automation testing.
- The main test suite is driven by Gherkin features in the features/ folder and step definitions in the StepDefinitions/ folder.
- The project is organized around browser automation, page objects, reusable helpers, and data files rather than a single monolithic test script.

## Key folders
- Use the below folders to store generated or authored code in the appropriate locations. Avoid creating new top-level folders unless absolutely necessary.
- features/: Gherkin scenarios and business-focused test flows.
- StepDefinitions/: Cucumber step implementations that glue features to the automation layer.
- pages/: Page object abstractions for UI interactions and selectors.
- helper/: Reporting, utilities, and support code.
- utils/: Shared helper logic.
- config/: Environment and configuration helpers.
- test-data/: External input files such as CSV or Excel data.

## How to run tests
- Run the default Cucumber suite with npm test.
- Run browser-specific suites with npm run test:chrome, npm run test:firefox, npm run test:webkit, or npm run test:msedge.
- Generate a report with npm run test:report.
- Use npm run test:debug to run tests in debug mode with a visible browser window.

## Coding conventions
- Keep the implementation in Java and follow the existing style used in the repository.
- Prefer adding or updating step definitions in StepDefinitions/ for new behavior rather than creating ad hoc scripts.
- Keep page-specific selectors, waits, and interactions inside page objects or helper modules rather than embedding them directly in step files.
- Reuse existing helper utilities for logging, file handling, and reporting.
- Preserve the existing naming conventions for feature files, step files, and related utilities.

## Test authoring guidance
- Keep Gherkin scenarios readable and focused on user behavior.
- Implement steps in a deterministic, resilient way and prefer explicit waits over brittle timing assumptions.
- Avoid hard-coded credentials or secrets; use environment variables and existing config patterns.
- Keep test data in test-data/ and reference it consistently when a scenario depends on external input.

## Environment and reliability
- Respect storageState.json and other environment-dependent state files when working on authenticated flows.
- When a change affects the Salesforce workflow, update the relevant feature and its corresponding steps together.
- Prefer small, targeted changes that fit the existing structure of the project.
