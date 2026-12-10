package stepDefinitions;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObject.TestCoverageAnalyserPage;

public class Hooks {

    private final TestCoverageAnalyserContext context;

    public Hooks(TestCoverageAnalyserContext context) {
        this.context = context;
    }

    @Before
    public void setUp() throws IOException {
        context.createTestFiles();

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (context.isHeadless()) {
            options.addArguments("--headless=new");
        }

        Map<String, Object> preferences = new HashMap<>();
        preferences.put("download.default_directory", context.getDownloadDirectory().toString());
        preferences.put("download.prompt_for_download", false);
        preferences.put("safebrowsing.enabled", true);
        options.setExperimentalOption("prefs", preferences);

        ChromeDriver driver = new ChromeDriver(options);
        context.setDriver(driver);

        Map<String, Object> downloadSettings = new HashMap<>();
        downloadSettings.put("behavior", "allow");
        downloadSettings.put("downloadPath", context.getDownloadDirectory().toString());
        driver.executeCdpCommand("Page.setDownloadBehavior", downloadSettings);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.get(context.getAppUrl());

        TestCoverageAnalyserPage page = new TestCoverageAnalyserPage(driver);
        context.setPage(page);
        page.waitForPageReady();
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {
        try {
            if (scenario.isFailed() && context.getDriver() instanceof TakesScreenshot screenshotDriver) {
                scenario.attach(
                        screenshotDriver.getScreenshotAs(OutputType.BYTES),
                        "image/png",
                        scenario.getName());
            }
        } finally {
            try {
                if (context.getDriver() != null) {
                    context.getDriver().quit();
                }
            } finally {
                context.setDriver(null);
                context.setPage(null);
                context.deleteTestFiles();
            }
        }
    }
}
