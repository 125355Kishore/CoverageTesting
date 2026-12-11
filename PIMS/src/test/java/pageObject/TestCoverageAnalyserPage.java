package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCoverageAnalyserPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By heading = By.xpath("//h1[normalize-space()='Test Coverage Analyser']");
    private final By readyStatus = By.xpath("//*[normalize-space()='Analyser is ready']");
    private final By featurePathField =
            By.xpath("//*[normalize-space()='Feature Files Path *']/following::input[1]");
    private final By requirementField =
            By.xpath("//*[normalize-space()='New Requirement *']/following::*[self::textarea or self::input][1]");
    private final By analyseButton =
            By.xpath("//button[contains(normalize-space(.), 'Analyse Coverage')]");
    private final By analysisResultsHeading =
            By.xpath("//*[self::h2 or self::h3][normalize-space()='Analysis Results']");
    private final By exportJsonButton =
            By.xpath("//button[contains(normalize-space(.), 'Export JSON')]");

    public TestCoverageAnalyserPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitForPageReady() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(heading));
        wait.until(ExpectedConditions.visibilityOfElementLocated(readyStatus));
    }

    public boolean areRequiredFieldsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(featurePathField)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(requirementField)).isDisplayed();
    }

    public void enterFeatureFilesPath(String path) {
        replaceText(wait.until(ExpectedConditions.visibilityOfElementLocated(featurePathField)), path);
    }

    public void enterRequirement(String requirement) {
        replaceText(wait.until(ExpectedConditions.visibilityOfElementLocated(requirementField)), requirement);
    }

    public void clearFeatureFilesPath() {
        clearField(wait.until(ExpectedConditions.visibilityOfElementLocated(featurePathField)));
    }

    public void clearRequirement() {
        clearField(wait.until(ExpectedConditions.visibilityOfElementLocated(requirementField)));
    }

    public String getFeatureFilesPath() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(featurePathField)).getAttribute("value");
    }

    public String getRequirement() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(requirementField)).getAttribute("value");
    }

    public boolean isAnalyseButtonEnabled() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(analyseButton)).isEnabled();
    }

    public void waitForAnalyseButtonEnabled(boolean enabled) {
        wait.until(driver -> driver.findElement(analyseButton).isEnabled() == enabled);
    }

    public void analyseCoverage() {
        wait.until(ExpectedConditions.elementToBeClickable(analyseButton)).click();
    }

    public void waitForAnalysisResults(Duration timeout) {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(analysisResultsHeading));
    }

    public String getPageText() {
        return driver.findElement(By.tagName("body")).getText();
    }

    public void openResultsTab(String tabName) {
        wait.until(ExpectedConditions.elementToBeClickable(resultsTab(tabName))).click();
    }

    public void exportJson() {
        wait.until(ExpectedConditions.elementToBeClickable(exportJsonButton)).click();
    }

    public boolean isExportJsonButtonClickable() {
        return wait.until(ExpectedConditions.elementToBeClickable(exportJsonButton)).isEnabled();
    }

    public boolean isResultsTabActive(String tabName) {
        WebElement tab = wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTab(tabName)));
        return tab.getAttribute("class").contains("active");
    }

    private By resultsTab(String tabName) {
        return By.xpath("//button[contains(normalize-space(.), '" + tabName + "')]");
    }

    private void clearField(WebElement field) {
        field.click();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(Keys.BACK_SPACE);
    }

    private void replaceText(WebElement field, String value) {
        field.clear();
        field.sendKeys(value);
    }
}
