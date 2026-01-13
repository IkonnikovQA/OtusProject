package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.List;


public class WishlistDetailsPage {

     WebDriver driver;
     Wait<WebDriver> wait;

    By errorLocator = By.cssSelector(".container .alert-danger");
     By giftCardTitle = By.cssSelector(".card-title");
     By addGiftButton = By.xpath("//button[contains(@class,'btn-primary') and text()='Добавить подарок']");

    public WishlistDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(Exception.class);
    }

    /**
     * Проверяет, отображается ли ошибка на странице.
     * @return true, если ошибка видна
     */
    public boolean isErrorVisible() {
        return !driver.findElements(errorLocator).isEmpty();
    }

    /**
     * Возвращает текст ошибки на странице.
     * @return текст ошибки или пустая строка, если ошибки нет
     */
    public String getErrorText() {
        if (isErrorVisible()) {
            WebElement error = driver.findElement(errorLocator);
            return error.getText().trim();
        }
        return "";
    }

    /**
     * Возвращает текущее количество подарков на странице.
     * @return количество подарков
     */
    public int getGiftsCount() {
        List<WebElement> gifts = driver.findElements(giftCardTitle);
        return gifts.size();
    }

    /**
     * Нажимает кнопку "Добавить подарок".
     */
    public void clickAddGift() {
        wait.until(ExpectedConditions.elementToBeClickable(addGiftButton)).click();
    }

    /**
     * Проверяет, есть ли подарок с заданным именем на странице.
     * @param giftName имя подарка
     * @return true, если подарок найден
     */
    public boolean isGiftPresent(String giftName) {
        List<WebElement> gifts = driver.findElements(giftCardTitle);
        return gifts.stream().anyMatch(e -> e.getText().trim().contains(giftName));
    }

    /**
     * Ждёт появления нового подарка на странице, даже если имя одинаковое.
     * @param previousCount количество подарков до добавления
     * @param timeoutSec таймаут в секундах
     * @return true, если появился новый подарок
     */
    public boolean waitForNewGift(int previousCount, int timeoutSec) {
        try {
            Wait<WebDriver> giftWait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutSec))
                    .pollingEvery(Duration.ofMillis(500))
                    .ignoring(Exception.class);

            giftWait.until(d -> getGiftsCount() > previousCount);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
