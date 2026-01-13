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


public class CreateWishlistModal {
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(CreateWishlistModal.class);

    @FindBy(css = ".modal-title.h4")
    private WebElement modalTitle;

    @FindBy(css = "input[type='text']")
    private WebElement nameInput;

    @FindBy(css = "textarea")
    private WebElement descriptionTextarea;

    @FindBy(css = "button.btn-secondary")
    private WebElement cancelButton;

    @FindBy(css = "button[type='submit']")
    private WebElement createButton;

    public CreateWishlistModal(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);

        wait.until(ExpectedConditions.visibilityOf(modalTitle));
        wait.until(ExpectedConditions.textToBePresentInElement(modalTitle, "Создать новый список желаний"));
    }

    public void createWishlist(String name, String description) {
        wait.until(ExpectedConditions.visibilityOf(nameInput));
        wait.until(ExpectedConditions.elementToBeClickable(nameInput));

        nameInput.clear();
        nameInput.sendKeys(name);

        if (description != null && !description.isEmpty()) {
            descriptionTextarea.clear();
            descriptionTextarea.sendKeys(description);
        }

        wait.until(ExpectedConditions.elementToBeClickable(createButton));
        createButton.click();
        logger.info("Создан новый список желаний: {}", name);
    }
}
