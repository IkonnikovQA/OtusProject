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
import java.util.List;
import java.util.stream.Collectors;


public class WishlistsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(WishlistsPage.class);

    @FindBy(tagName = "h2")
    private WebElement pageTitle;

    @FindBy(css = "button.btn-primary")
    private WebElement createNewListButton;

    @FindBy(css = ".g-4.row .card")
    private List<WebElement> wishlistCards;

    @FindBy(css = ".g-4.row .card .card-title")
    private List<WebElement> wishlistTitles;

    @FindBy(css = ".g-4.row")
    private WebElement wishlistsContainer;

    @FindBy(css = ".g-4.row .card .btn-primary")
    private List<WebElement> viewButtons;


    public WishlistsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);

        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        wait.until(ExpectedConditions.textToBePresentInElement(pageTitle, "Мои списки желаний"));
    }

    public void clickCreateNewList() {
        wait.until(ExpectedConditions.elementToBeClickable(createNewListButton));
        createNewListButton.click();
        logger.info("Нажата кнопка 'Создать новый список'");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public int getWishlistsCount() {

        try {
            wait.until(ExpectedConditions.visibilityOf(wishlistsContainer));
            Thread.sleep(500);
            return wishlistCards.size();
        } catch (Exception e) {
            logger.warn("Не удалось получить количество списков, возвращаем 0");
            return 0;
        }
    }

    public List<String> getWishlistTitles() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(wishlistTitles));
            return wishlistTitles.stream()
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
            wait.until(ExpectedConditions.elementToBeClickable(viewButtons.get(index)));
            viewButtons.get(index).click();
            logger.info("Клик по кнопке 'Просмотр' для списка: {}", wishlistName);

            wait.until(ExpectedConditions.urlContains("/wishlists/"));
            return true;
        } catch (Exception e) {
            logger.error("Ошибка при открытии списка {}: {}", wishlistName, e.getMessage());
            return false;
        }
    }
}