package pages;

import config.Config;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open the login page")
    public LoginPage open() {
        driver.get(Config.BASE_URL);
        return this;
    }

    @Step("Log in as {user}")
    public ProductsPage loginAs(String user) {
        type(usernameField, user);
        type(passwordField, Config.PASSWORD);
        click(loginButton);
        return new ProductsPage(driver);
    }

    @Step("Log in as {user} expecting an error")
    public String loginExpectingError(String user, String password) {
        type(usernameField, user);
        type(passwordField, password);
        click(loginButton);
        return text(errorMessage);
    }
}