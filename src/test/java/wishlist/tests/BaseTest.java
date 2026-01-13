package wishlist.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import wishlist.utils.TestDataManager;
import wishlist.utils.WebDriverFactory;

import java.time.Duration;


public abstract class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl;

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);


    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        baseUrl = TestDataManager.getBaseUrl();
        logger.info("Драйвер инициализирован. Базовый URL: {}", baseUrl);
    }


    @AfterEach
    public void tearDown() {
        WebDriverFactory.closeDriver();
    }
}
