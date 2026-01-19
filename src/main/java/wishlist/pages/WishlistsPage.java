package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;


public class WishlistsPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(WishlistsPage.class);

    private final By pageTitleLocator = By.tagName("h2");
    private final By createNewListButtonLocator = By.cssSelector("button.btn-primary");
    private final By wishlistCardsLocator = By.cssSelector(".g-4.row .card");
    private final By wishlistTitlesLocator = By.cssSelector(".g-4.row .card .card-title");
    private final By wishlistsContainerLocator = By.cssSelector(".g-4.row");
    private final By viewButtonsLocator = By.cssSelector(".g-4.row .card .btn-primary");

    public WishlistsPage(WebDriver driver) {
        super(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitleLocator));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(pageTitleLocator, "Мои списки желаний"));
    }

    public void clickCreateNewList() {
        waitForElementToBeClickable(createNewListButtonLocator);
        findElement(createNewListButtonLocator).click();
        logger.info("Нажата кнопка 'Создать новый список'");
    }

    public String getPageTitle() {
        return findElement(pageTitleLocator).getText();
    }

    public int getWishlistsCount() {

        try {
            waitForElementToBeVisible(wishlistsContainerLocator);
            Thread.sleep(500);
            return findElements(wishlistCardsLocator).size();
        } catch (Exception e) {
            logger.warn("Не удалось получить количество списков, возвращаем 0");
            return 0;
        }
    }

    public List<String> getWishlistTitles() {
        try {
            waitForElementToBeVisible(wishlistTitlesLocator);
            return findElements(wishlistTitlesLocator).stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            logger.warn("Не удалось получить заголовки списков: {}", e.getMessage());
            return List.of();
        }
    }


    public boolean waitForWishlistToAppear(String wishlistName, int timeoutSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        try {
            return customWait.until(driver -> {
                List<String> titles = getWishlistTitles();
                logger.debug("Текущие заголовки списков: {}", titles);
                return titles.contains(wishlistName);
            });
        } catch (Exception e) {
            logger.warn("Список с именем '{}' не появился в течение {} секунд", wishlistName, timeoutSeconds);
            return false;
        }
    }

    public boolean openWishlist(String wishlistName) {
        logger.info("Открытие списка: {}", wishlistName);

        List<String> titles = getWishlistTitles();
        int index = titles.indexOf(wishlistName);

        if (index == -1) {
            logger.warn("Список '{}' не найден среди: {}", wishlistName, titles);
            return false;
        }

        try {
            WebElement viewButton = findElements(viewButtonsLocator).get(index);
            waitForElementToBeClickable(viewButtonsLocator);
            viewButton.click();
            logger.info("Клик по кнопке 'Просмотр' для списка: {}", wishlistName);

            wait.until(ExpectedConditions.urlContains("/wishlists/"));
            return true;
        } catch (Exception e) {
            logger.error("Ошибка при открытии списка {}: {}", wishlistName, e.getMessage());
            return false;
        }
    }
}