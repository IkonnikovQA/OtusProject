package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateGiftModal extends BasePage {
    private final By nameInput = By.xpath("//label[text()='Название']/following-sibling::input");
    private final By descriptionInput = By.xpath("//label[text()='Описание']/following-sibling::textarea");
    private final By urlInput = By.xpath("//label[contains(text(),'Ссылка на магазин')]/following-sibling::input");
    private final By priceInput = By.xpath("//label[contains(text(),'Цена')]/following-sibling::input");
    private final By imageInput = By.xpath("//label[contains(text(),'Ссылка на изображение')]/following-sibling::input");
    private final By submitButton = By.xpath("//button[text()='Добавить']");

    public CreateGiftModal(WebDriver driver) {
        super(driver);
    }

    public void createGift(String name, String description, String url, String price, String imageUrl) {
        findElement(nameInput).sendKeys(name);
        findElement(descriptionInput).sendKeys(description);
        findElement(urlInput).sendKeys(url);
        findElement(priceInput).clear();
        findElement(priceInput).sendKeys(price);
        findElement(imageInput).sendKeys(imageUrl);
        findElement(submitButton).click();
    }
}
