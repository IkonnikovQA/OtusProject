package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class LoginPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    private final By usernameInputLocator = By.cssSelector("input[type='text']");
    private final By passwordInputLocator = By.cssSelector("input[type='password']");
    private final By submitButtonLocator = By.cssSelector("button[type='submit']");
    private final By pageTitleLocator = By.xpath("//h2[contains(text(), 'Вход в систему')]");

    public LoginPage(WebDriver driver) {
        super(driver);

        wait.until(ExpectedConditions.urlContains("login"));
        waitForElementToBeVisible(usernameInputLocator);
        waitForElementToBeVisible(passwordInputLocator);

        logger.info("Страница логина загружена");
    }

    public void login(String username, String password) {
        WebElement usernameInput = findElement(usernameInputLocator);
        WebElement passwordInput = findElement(passwordInputLocator);
        WebElement submitButton = findElement(submitButtonLocator);
        
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        wait.until(ExpectedConditions.visibilityOf(passwordInput));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));

        usernameInput.clear();
        usernameInput.sendKeys(username);

        passwordInput.clear();
        passwordInput.sendKeys(password);

        submitButton.click();

        logger.info("Форма логина заполнена для пользователя: {}", username);
    }
}