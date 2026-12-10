# Zurich Policy Center Automation Project

This project contains the Guidewire Policy Center workflow automation with Selenium, Cucumber, JUnit, and Extent Report integration.

## Project Structure

```text
src/
  test/
    java/
      pageObject/
        LoginPage.java
        PolicyCenterPage.java
      stepDefinitions/
        Hooks.java
        PolicyCenterSteps.java
      testRunners/
        TestRunner.java
      utlis/
        BaseTestClass.java
        CommonUtils.java
        Configuration.java
        JsonDataReader.java
    resources/
      Config.properties
      extent-config.xml
      extent.properties
      features/
        001-PolicyCenter.feature
      testData/
        policycenter-data.json


## Run tests

### Test Coverage Analyser UI suite

With the Test Coverage Analyser running at `http://localhost:3000/`, run its Selenium checks with:

```bash
mvn -Dtest=TestRunner test
```

The scenarios are defined in `src/test/resources/features/test-coverage-analyser.feature`. Each scenario creates a temporary Gherkin fixture under `target/` and removes it afterward. Chrome runs headed by default (`headless=false` in `src/test/resources/Config.properties`); set it to `true` for headless execution. Configure the app URL with `CoverageAppUrl` in that file, or override it with `-Dcoverage.appUrl=http://host:port/` or the `COVERAGE_APP_URL` environment variable.

### Prerequisites

- JDK 17; set `JAVA_HOME` to its installation directory and ensure `%JAVA_HOME%\bin` is on `PATH`.
- Apache Maven 3.9 or later.

Confirm the runtime with `java -version` and `mvn -version`, then run:

```bash
mvn clean test
```
