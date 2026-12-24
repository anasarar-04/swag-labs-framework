package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInfoPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    @Step("Fill checkout info: {first} {last}, zip {zip}")
    public CheckoutInfoPage fill(String first, String last, String zip) {
        type(firstNameField, first);
        type(lastNameField, last);
        type(zipField, zip);
        return this;
    }

    @Step("Continue to checkout overview")
    public CheckoutOverviewPage continueToOverview() {
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }

    @Step("Continue expecting an error")
    public String continueExpectingError() {
        click(continueButton);
        return text(errorMessage);
    }
}