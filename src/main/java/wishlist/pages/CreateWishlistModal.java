package wishlist.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class CreateWishlistModal extends BasePage {
    private static final Logger logger = LogManager.getLogger(CreateWishlistModal.class);

    private final By modalTitleLocator = By.cssSelector(".modal-title.h4");
    private final By nameInputLocator = By.cssSelector("input[type='text']");
    private final By descriptionTextareaLocator = By.cssSelector("textarea");
    private final By cancelButtonLocator = By.cssSelector("button.btn-secondary");
    private final By createButtonLocator = By.cssSelector("button[type='submit']");

    public CreateWishlistModal(WebDriver driver) {
        super(driver);
        
        waitForElementToBeVisible(modalTitleLocator);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(modalTitleLocator, "Создать новый список желаний"));
    }

    public void createWishlist(String name, String description) {
        WebElement nameInput = findElement(nameInputLocator);
        wait.until(ExpectedConditions.visibilityOf(nameInput));
        wait.until(ExpectedConditions.elementToBeClickable(nameInput));

        nameInput.clear();
        nameInput.sendKeys(name);

        if (description != null && !description.isEmpty()) {
            WebElement descriptionTextarea = findElement(descriptionTextareaLocator);
            descriptionTextarea.clear();
            descriptionTextarea.sendKeys(description);
        }

        WebElement createButton = findElement(createButtonLocator);
        wait.until(ExpectedConditions.elementToBeClickable(createButton));
        createButton.click();
        logger.info("Создан новый список желаний: {}", name);
    }
}
