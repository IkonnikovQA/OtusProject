package wishlist.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;


public class RegistrationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(RegistrationPage.class);

    @FindBy(css = "input[type='text']")
    private WebElement usernameInput;

    @FindBy(css = "input[type='email']")
    private WebElement emailInput;

    @FindBy(css = "input[type='password']")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//h2[contains(text(), 'Регистрация')]")
    private WebElement pageTitle;

    @FindBy(css = "div.alert-danger")
    private WebElement errorAlert;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);

        wait.until(ExpectedConditions.urlContains("register"));
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        wait.until(ExpectedConditions.visibilityOf(passwordInput));

        logger.info("Страница регистрации загружена");
    }

    /**
     * Регистрирует пользователя и возвращает результат операции
     * @return true если регистрация успешна, false если пользователь уже существует
     */
    public boolean registerUser(String username, String email, String password) {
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

    /**
     * Проверяет, отображается ли сообщение об ошибке
     */
    public boolean isErrorAlertVisible() {
        try {
            return errorAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Получает текст сообщения об ошибке
     */
    public String getErrorText() {
        try {
            return errorAlert.getText();
        } catch (Exception e) {
            return "Не удалось получить текст ошибки";
        }
    }

    /**
     * Проверяет, успешно ли завершена регистрация (редирект на login)
     */
    public boolean isRegistrationSuccessful() {
        return driver.getCurrentUrl().contains("login");
    }
}