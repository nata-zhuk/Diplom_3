package tests;

import driver.WebDriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeAll
    static void writeEnvironment() throws IOException {
        Path dir = Paths.get("target/allure-results");
        Files.createDirectories(dir);

        String browser = System.getProperty("browser", "chrome").toLowerCase();
        String version = browser.equals("yandex")
                ? "154.0.8037.1267"
                : "158.0.8127.108";

        String content = "Browser=" + browser + System.lineSeparator()
                + "Browser.Version=" + version + System.lineSeparator();

        Files.write(dir.resolve("environment.properties"), content.getBytes());
    }

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}