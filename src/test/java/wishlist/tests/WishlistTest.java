package wishlist.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wishlist.pages.*;
import wishlist.tests.assertions.WishlistAssertions;
import wishlist.utils.TestDataManager;


public class WishlistTest extends BaseTest {

    private static TestDataManager.TestUser testUser;


    @BeforeAll
    public static void setupClass() {
        testUser = TestDataManager.getTestUser();
        logger.info("Используется тестовый пользователь: {}", testUser.username);
    }


    @BeforeEach
    public void loginUser() {
        super.setUp();

        driver.get(baseUrl + "/login");
        LoginPage loginPage = new LoginPage(driver);

        try {
            driver.get(baseUrl + "/register");
            RegistrationPage registrationPage = new RegistrationPage(driver);
            registrationPage.registerUser(testUser.username, testUser.email, testUser.password);
        } catch (Exception e) {
            logger.warn("Регистрация не удалась (возможно, пользователь уже существует): {}", e.getMessage());
        }

        driver.get(baseUrl + "/login");
        loginPage.login(testUser.username, testUser.password);

        wait.until(ExpectedConditions.urlToBe(baseUrl + "/wishlists"));
        logger.info("Авторизация пользователя {} прошла успешно", testUser.username);
    }


    @Test
    public void shouldSuccessfullyCreateNewWishlist() {
        WishlistsPage wishlistsPage = new WishlistsPage(driver);

        String newWishlistName = "Тестовый список " + System.currentTimeMillis();
        String newWishlistDescription = "Описание тестового списка";

        int initialCount = wishlistsPage.getWishlistsCount();
        logger.info("Начальное количество списков: {}", initialCount);

        wishlistsPage.clickCreateNewList();
        new CreateWishlistModal(driver).createWishlist(newWishlistName, newWishlistDescription);

        wait.until(ExpectedConditions.urlToBe(baseUrl + "/wishlists"));

        // Проверка в тестовом методе вместо внутри Page-объекта
        boolean isListAppeared = wishlistsPage.waitForWishlistToAppear(newWishlistName, 10);
        Assertions.assertTrue(isListAppeared, "Список не появился после создания");

        int finalCount = wishlistsPage.getWishlistsCount();
        Assertions.assertEquals(initialCount + 1, finalCount, "Количество списков не увеличилось");

        logger.info("Тест создания списка успешно завершен");
    }




    @Test
    public void shouldSuccessfullyAddGiftToWishlist() {
        WishlistsPage wishlistsPage = new WishlistsPage(driver);

        String newWishlistName = "Список для подарков";
        wishlistsPage.clickCreateNewList();
        CreateWishlistModal createModal = new CreateWishlistModal(driver);
        createModal.createWishlist(newWishlistName, "Описание списка");

        // Проверка в тестовом методе
        boolean isCreated = wishlistsPage.waitForWishlistToAppear(newWishlistName, 15);
        Assertions.assertTrue(isCreated, "Список не появился на странице");
        
        logger.info("Список '{}' успешно создан", newWishlistName);

        wishlistsPage.openWishlist(newWishlistName);
        wait.until(ExpectedConditions.urlContains("/wishlists/"));
        WishlistDetailsPage detailsPage = new WishlistDetailsPage(driver);

        int initialGifts = detailsPage.getGiftsCount();
        logger.info("Начальное количество подарков: {}", initialGifts);

        detailsPage.clickAddGift();
        CreateGiftModal giftModal = new CreateGiftModal(driver);
        String newGiftName = "Тестовый подарок";
        giftModal.createGift(
                newGiftName,
                "Описание подарка",
                "https://books.yandex.ru/",
                "500",
                "https://api.bookmate.ru/assets/audiobooks-covers/1b/23/V3dafsut-large.jpeg?image_hash=27731e9ed8adaafcc015eafee4d714e1"
        );

        if (detailsPage.isErrorVisible()) {
            String errorText = detailsPage.getErrorText();
            logger.error("Ошибка при добавлении подарка: {}", errorText);
            Assertions.fail("Ошибка при добавлении подарка: " + errorText);
        }

        boolean isGiftVisible = detailsPage.waitForNewGift(initialGifts, 5);
        Assertions.assertTrue(isGiftVisible, "Подарок не появился на странице");

        int finalGifts = detailsPage.getGiftsCount();
        Assertions.assertEquals(initialGifts + 1, finalGifts, "Количество подарков не увеличилось");

        logger.info("Подарок '{}' успешно добавлен", newGiftName);
    }
}
