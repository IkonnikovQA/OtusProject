package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;


public class RegistrationPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(RegistrationPage.class);

    private final By usernameInputLocator = By.cssSelector("input[type='text']");
    private final By emailInputLocator = By.cssSelector("input[type='email']");
    private final By passwordInputLocator = By.cssSelector("input[type='password']");
    private final By submitButtonLocator = By.cssSelector("button[type='submit']");
    private final By pageTitleLocator = By.xpath("//h2[contains(text(), 'Регистрация')]");
    private final By errorAlertLocator = By.cssSelector("div.alert-danger");

    public RegistrationPage(WebDriver driver) {
        super(driver);

        wait.until(ExpectedConditions.urlContains("register"));
        waitForElementToBeVisible(usernameInputLocator);
        waitForElementToBeVisible(emailInputLocator);
        waitForElementToBeVisible(passwordInputLocator);

        logger.info("Страница регистрации загружена");
    }


    public boolean registerUser(String username, String email, String password) {
        WebElement usernameInput = findElement(usernameInputLocator);
        WebElement emailInput = findElement(emailInputLocator);
        WebElement passwordInput = findElement(passwordInputLocator);
        WebElement submitButton = findElement(submitButtonLocator);
        
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));

        usernameInput.clear();
        usernameInput.sendKeys(username);

        emailInput.clear();
        emailInput.sendKeys(email);

        passwordInput.clear();
        passwordInput.sendKeys(password);

        submitButton.click();

        logger.info("Форма регистрации заполнена для пользователя: {}", username);

        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(driver -> {
                String currentUrl = driver.getCurrentUrl();
                boolean isRedirected = currentUrl.contains("login");
                boolean hasError = isErrorAlertVisible();

                return isRedirected || hasError;
            });

            if (isErrorAlertVisible()) {
                String errorText = getErrorText();
                logger.warn("Ошибка регистрации: {}", errorText);
                return false;
            }

            logger.info("Регистрация пользователя {} успешна", username);
            return true;

        } catch (Exception e) {
            logger.warn("Таймаут при ожидании результата регистрации: {}", e.getMessage());
            if (isErrorAlertVisible()) {
                logger.warn("Обнаружена ошибка после таймаута: {}", getErrorText());
                return false;
            }

            if (driver.getCurrentUrl().contains("register")) {
                logger.warn("Регистрация не завершилась редиректом");
                return false;
            }

            logger.info("Произошел редирект на: {}", driver.getCurrentUrl());
            return true;
        }
    }


    public boolean isErrorAlertVisible() {
        try {
            return findElement(errorAlertLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


    public String getErrorText() {
        try {
            return findElement(errorAlertLocator).getText();
        } catch (Exception e) {
            return "Не удалось получить текст ошибки";
        }
    }


    public boolean isRegistrationSuccessful() {
        return driver.getCurrentUrl().contains("login");
    }
}