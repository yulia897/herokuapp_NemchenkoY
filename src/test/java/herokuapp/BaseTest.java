package herokuapp;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BaseTest {

    protected static final String BASE_URL = System.getProperty(
            "baseUrl", System.getenv().getOrDefault("BASE_URL", "https://the-internet.herokuapp.com"));

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected abstract ChromeOptions configureOptions();

    @BeforeEach
    public void setUp() {
        ChromeOptions options = configureOptions();
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void open(String path) {
        driver.get(BASE_URL + path);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
