package stepDefinitions;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.stream.Stream;

import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.TestCoverageAnalyserPage;

public class TestCoverageAnalyserSteps {

    private final TestCoverageAnalyserContext context;

    public TestCoverageAnalyserSteps(TestCoverageAnalyserContext context) {
        this.context = context;
    }

    @Given("the Test Coverage Analyser page is ready")
    public void theTestCoverageAnalyserPageIsReady() {
        page().waitForPageReady();
    }

    @Then("the page shows the analyser title, ready status, and required fields")
    public void thePageShowsTheTitleStatusAndRequiredFields() {
        String pageText = page().getPageText();
        assertTrue(pageText.contains("Test Coverage Analyser"));
        assertTrue(pageText.contains("Analyser is ready"));
        assertTrue(page().areRequiredFieldsDisplayed());
    }

    @When("both required fields are cleared")
    public void bothRequiredFieldsAreCleared() {
        page().clearFeatureFilesPath();
        page().clearRequirement();
        page().waitForAnalyseButtonEnabled(false);
    }

    @When("only the feature files path is entered")
    public void onlyTheFeatureFilesPathIsEntered() {
        page().clearRequirement();
        page().enterFeatureFilesPath(featurePath());
        page().waitForAnalyseButtonEnabled(false);
    }

    @When("only the requirement is entered")
    public void onlyTheRequirementIsEntered() {
        page().clearFeatureFilesPath();
        page().enterRequirement(context.getRequirement());
        page().waitForAnalyseButtonEnabled(false);
    }

    @When("both required fields are populated")
    public void bothRequiredFieldsArePopulated() {
        page().enterFeatureFilesPath(featurePath());
        page().enterRequirement(context.getRequirement());
        page().waitForAnalyseButtonEnabled(true);
    }

    @Then("the Analyse Coverage button is enabled")
    public void theAnalyseCoverageButtonIsEnabled() {
        assertTrue(page().isAnalyseButtonEnabled());
    }

    @Then("the Analyse Coverage button is disabled")
    public void theAnalyseCoverageButtonIsDisabled() {
        assertFalse(page().isAnalyseButtonEnabled());
    }

    @When("the requirement is cleared")
    public void theRequirementIsCleared() {
        page().clearRequirement();
        assertTrue(page().getRequirement().isEmpty());
        page().waitForAnalyseButtonEnabled(false);
    }

    @When("the requirement is restored and the feature path is cleared")
    public void theRequirementIsRestoredAndTheFeaturePathIsCleared() {
        page().enterRequirement(context.getRequirement());
        page().clearFeatureFilesPath();
        assertTrue(page().getFeatureFilesPath().isEmpty());
        page().waitForAnalyseButtonEnabled(false);
    }

    @When("the coverage analysis is submitted")
    public void theCoverageAnalysisIsSubmitted() {
        page().analyseCoverage();
    }

    @Then("the analysis result sections are displayed")
    public void theAnalysisResultSectionsAreDisplayed() {
        page().waitForAnalysisResults(Duration.ofSeconds(90));
        String results = page().getPageText();
        assertTrue(results.contains("Automation Analysis"));
        assertTrue(results.contains("features"));
        assertTrue(results.contains("scenarios"));
        assertTrue(results.contains("Coverage Heatmap"));
        assertTrue(results.contains("Impacted Tests"));
        assertTrue(results.contains("Suggested Scenarios"));
    }

    @When("the {string} result tab is opened")
    public void theResultTabIsOpened(String tabName) {
        page().openResultsTab(tabName);
    }

    @Then("the {string} result tab is active")
    public void theResultTabIsActive(String tabName) {
        assertTrue("Expected the " + tabName + " results tab to be active",
                page().isResultsTabActive(tabName));
    }

    @Then("the Export JSON button is clickable")
    public void theExportJsonButtonIsClickable() {
        assertTrue("Expected the Export JSON button to be clickable",
                page().isExportJsonButtonClickable());
    }

    @When("the JSON report is exported")
    public void theJsonReportIsExported() {
        page().exportJson();
    }

    @Then("a non-empty JSON report is downloaded")
    public void aNonEmptyJsonReportIsDownloaded() {
        assertTrue("Expected an exported JSON file",
                new WebDriverWait(context.getDriver(), Duration.ofSeconds(20))
                        .until(ignored -> hasJsonExport()));
    }

    private TestCoverageAnalyserPage page() {
        return context.getPage();
    }

    private String featurePath() {
        return context.getFeatureDirectory().toString();
    }

    private boolean hasJsonExport() {
        Path downloadDirectory = context.getDownloadDirectory();
        try (Stream<Path> files = Files.list(downloadDirectory)) {
            return files.anyMatch(file -> file.getFileName().toString().endsWith(".json")
                    && file.toFile().length() > 0);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to inspect the JSON download directory", e);
        }
    }
}
