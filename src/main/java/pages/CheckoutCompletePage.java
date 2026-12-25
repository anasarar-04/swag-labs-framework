package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private final By header = By.cssSelector("[data-test='complete-header']");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    @Step("Read the completion header")
    public String getHeader() {
        return text(header);
    }

    @Step("Go back to products")
    public ProductsPage backHome() {
        click(backHomeButton);
        return new ProductsPage(driver);
    }
}