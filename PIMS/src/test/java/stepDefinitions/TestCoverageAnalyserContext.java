package stepDefinitions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.Properties;
import java.util.stream.Stream;

import org.openqa.selenium.WebDriver;

import pageObject.TestCoverageAnalyserPage;

public class TestCoverageAnalyserContext {

    private static final String TEST_REQUIREMENT =
            "As a shopper, I want to add a product to my cart so I can purchase it later. "
                    + "When I add an available product, it should appear in the cart.";
    private static final String FEATURE_CONTENT = String.join(System.lineSeparator(),
            "Feature: Shopping cart",
            "  Scenario: Add an available product to the cart",
            "    Given a shopper is viewing an available product",
            "    When the shopper adds the product to the cart",
            "    Then the product is shown in the cart",
            "");

    private final Properties properties = new Properties();
    private WebDriver driver;
    private TestCoverageAnalyserPage page;
    private Path featureDirectory;
    private Path downloadDirectory;

    public TestCoverageAnalyserContext() throws IOException {
        try (var input = Files.newInputStream(Paths.get("src/test/resources/Config.properties"))) {
            properties.load(input);
        }
    }

    public void createTestFiles() throws IOException {
        Path targetDirectory = Paths.get("target").toAbsolutePath();
        Files.createDirectories(targetDirectory);
        featureDirectory = Files.createTempDirectory(targetDirectory, "coverage-features-");
        downloadDirectory = Files.createTempDirectory(targetDirectory, "coverage-downloads-");
        Files.writeString(featureDirectory.resolve("shopping-cart.feature"), FEATURE_CONTENT);
    }

    public void deleteTestFiles() throws IOException {
        deleteDirectory(featureDirectory);
        deleteDirectory(downloadDirectory);
        featureDirectory = null;
        downloadDirectory = null;
    }

    private void deleteDirectory(Path directory) throws IOException {
        if (directory == null || !Files.exists(directory)) {
            return;
        }
        try (Stream<Path> paths = Files.walk(directory)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(path);
            }
        }
    }

    public String getRequirement() {
        return TEST_REQUIREMENT;
    }

    public String getAppUrl() {
        String systemProperty = System.getProperty("coverage.appUrl");
        if (systemProperty != null && !systemProperty.isBlank()) {
            return systemProperty;
        }

        String environmentVariable = System.getenv("COVERAGE_APP_URL");
        if (environmentVariable != null && !environmentVariable.isBlank()) {
            return environmentVariable;
        }

        return properties.getProperty("CoverageAppUrl", "http://localhost:3000/");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless", "false"));
    }

    public Path getFeatureDirectory() {
        return featureDirectory;
    }

    public Path getDownloadDirectory() {
        return downloadDirectory;
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public TestCoverageAnalyserPage getPage() {
        return page;
    }

    public void setPage(TestCoverageAnalyserPage page) {
        this.page = page;
    }
}
