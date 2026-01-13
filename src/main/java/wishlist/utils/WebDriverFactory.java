package wishlist.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URL;
import java.time.Duration;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WebDriverFactory {
     private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
     private static final Logger logger = LogManager.getLogger(WebDriverFactory.class);

     public static WebDriver createDriver() {
         String browser = TestDataManager.getProperty("browser", "chrome");
         boolean isRemote = Boolean.parseBoolean(TestDataManager.getProperty("remote", "false"));
         String remoteUrl = TestDataManager.getProperty("remote.url", "http://localhost:4444/wd/hub");

         try {
             WebDriver webDriver;
             if (isRemote) {
                 webDriver = createRemoteDriver(browser, remoteUrl);
             } else {
                 webDriver = createLocalDriver(browser);
             }

             webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
             webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
             webDriver.manage().window().maximize();

             driverThreadLocal.set(webDriver);

             logger.info("WebDriver успешно создан для браузера: {}", browser);
             return webDriver;

         } catch (Exception e) {
             logger.error("Ошибка при создании WebDriver: ", e);
             throw new RuntimeException("Не удалось создать WebDriver: " + e.getMessage(), e);
         }
     }

     public static void closeDriver() {
         WebDriver webDriver = driverThreadLocal.get();
         if (webDriver != null) {
             try {
                 webDriver.quit();
                 logger.info("WebDriver успешно закрыт");
             } catch (Exception e) {
                 logger.error("Ошибка при закрытии WebDriver: ", e);
             } finally {
                 driverThreadLocal.remove();
             }
         }
     }
public static WebDriver getCurrentDriver() {
    return driverThreadLocal.get();
}

public static void setDriver(WebDriver webDriver) {
    driverThreadLocal.set(webDriver);
}


    private static WebDriver createLocalDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                return new ChromeDriver(chromeOptions);

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                return new FirefoxDriver(firefoxOptions);

            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }

    private static WebDriver createRemoteDriver(String browser, String remoteUrl) throws Exception {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                return new RemoteWebDriver(new URL(remoteUrl), chromeOptions);

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                return new RemoteWebDriver(new URL(remoteUrl), firefoxOptions);

            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер для удаленного запуска: " + browser);
        }
    }
}