package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;


public class WishlistDetailsPage extends BasePage {

    private final By errorLocator = By.cssSelector(".container .alert-danger");
    private final By giftCardTitle = By.cssSelector(".card-title");
    private final By addGiftButton = By.xpath("//button[contains(@class,'btn-primary') and text()='Добавить подарок']");

    public WishlistDetailsPage(WebDriver driver) {
        super(driver);
    }


    public boolean isErrorVisible() {
        return isElementPresent(errorLocator);
    }


    public String getErrorText() {
        if (isErrorVisible()) {
            WebElement error = findElement(errorLocator);
            return error.getText().trim();
        }
        return "";
    }


    public int getGiftsCount() {
        List<WebElement> gifts = findElements(giftCardTitle);
        return gifts.size();
    }


    public void clickAddGift() {
        waitForElementToBeClickable(addGiftButton);
        findElement(addGiftButton).click();
    }


    public boolean isGiftPresent(String giftName) {
        List<WebElement> gifts = findElements(giftCardTitle);
        return gifts.stream().anyMatch(e -> e.getText().trim().contains(giftName));
    }


    public boolean waitForNewGift(int previousCount, int timeoutSec) {
        long startTime = System.currentTimeMillis();
        while ((System.currentTimeMillis() - startTime) < (timeoutSec * 1000)) {
            if (getGiftsCount() > previousCount) {
                return true;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return false;
    }
}
