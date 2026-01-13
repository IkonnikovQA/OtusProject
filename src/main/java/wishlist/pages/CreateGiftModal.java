package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateGiftModal {
    private final WebDriver driver;

    private final By nameInput = By.xpath("//label[text()='Название']/following-sibling::input");
    private final By descriptionInput = By.xpath("//label[text()='Описание']/following-sibling::textarea");
    private final By urlInput = By.xpath("//label[contains(text(),'Ссылка на магазин')]/following-sibling::input");
    private final By priceInput = By.xpath("//label[contains(text(),'Цена')]/following-sibling::input");
    private final By imageInput = By.xpath("//label[contains(text(),'Ссылка на изображение')]/following-sibling::input");
    private final By submitButton = By.xpath("//button[text()='Добавить']");

    public CreateGiftModal(WebDriver driver) {
        this.driver = driver;
    }

    public void createGift(String name, String description, String url, String price, String imageUrl) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(descriptionInput).sendKeys(description);
        driver.findElement(urlInput).sendKeys(url);
        driver.findElement(priceInput).clear();
        driver.findElement(priceInput).sendKeys(price);
        driver.findElement(imageInput).sendKeys(imageUrl);
        driver.findElement(submitButton).click();
    }
}
