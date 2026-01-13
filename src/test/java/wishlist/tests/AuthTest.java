package wishlist.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wishlist.pages.LoginPage;
import wishlist.pages.RegistrationPage;
import wishlist.pages.WishlistsPage;


public class AuthTest extends BaseTest {


    @Test
    public void shouldSuccessfullyRegisterAndLoginNewUser() {
        String newUsername = "testUser" + System.currentTimeMillis();
        String newEmail = newUsername + "@example.com";
        String newPassword = "Password123!";

        driver.get(baseUrl + "/register");
        logger.info("Открыта страница регистрации: {}", driver.getCurrentUrl());

        RegistrationPage registrationPage = new RegistrationPage(driver);
        boolean registrationSuccess = registrationPage.registerUser(newUsername, newEmail, newPassword);

        if (!registrationSuccess) {
            logger.warn("Регистрация не удалась, пробуем войти с уже существующими данными");
            driver.get(baseUrl + "/login");
            new LoginPage(driver).login(newUsername, newPassword);
        } else {
            logger.info("Регистрация пользователя {} прошла успешно", newUsername);
            wait.until(ExpectedConditions.urlToBe(baseUrl + "/login"));
            new LoginPage(driver).login(newUsername, newPassword);
        }

        wait.until(ExpectedConditions.urlToBe(baseUrl + "/wishlists"));
        WishlistsPage wishlistsPage = new WishlistsPage(driver);

        Assertions.assertEquals("Мои списки желаний",
                wishlistsPage.getPageTitle(),
                "Заголовок страницы не соответствует ожидаемому");

        logger.info("Тест регистрации и авторизации успешно завершен");
    }


    @Test
    public void shouldDisplayErrorWhenRegisteringExistingUser() {
        String existingUsername = "testUser1";
        String existingEmail = "testuser1@example.com";
        String existingPassword = "Password123!";

        driver.get(baseUrl + "/register");
        logger.info("Открыта страница регистрации (существующий пользователь)");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        boolean registrationSuccess = registrationPage.registerUser(existingUsername, existingEmail, existingPassword);

        Assertions.assertFalse(registrationSuccess,
                "Регистрация должна завершиться ошибкой для существующего пользователя");

        Assertions.assertTrue(registrationPage.isErrorAlertVisible(),
                "Не отображается сообщение об ошибке");

        String errorText = registrationPage.getErrorText();
        logger.info("Сообщение об ошибке: {}", errorText);

        Assertions.assertTrue(errorText.contains("Не удалось"),
                "Сообщение не содержит ожидаемый текст");

        Assertions.assertTrue(driver.getCurrentUrl().contains("register"),
                "При ошибке регистрации должны оставаться на странице регистрации");

        logger.info("Тест регистрации существующего пользователя успешно завершен");
    }
}
