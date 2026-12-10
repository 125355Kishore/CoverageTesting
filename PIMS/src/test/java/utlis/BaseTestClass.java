package utlis;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTestClass {

    public static WebDriver driver;
    public static Properties properties;

    public BaseTestClass() throws IOException {
        properties = new Properties();
        try (FileInputStream input = new FileInputStream(
                "src/test/resources/Config.properties")) {
            properties.load(input);
        }
    }

    public static void initialization() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        if ("true".equalsIgnoreCase(properties.getProperty("headless"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(properties.getProperty("AppUrl"));
    }
}
