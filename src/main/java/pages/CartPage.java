package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    private final By cartItems = By.cssSelector(".cart_item");
    private final By itemName = By.cssSelector(".inventory_item_name");
    private final By checkoutButton = By.cssSelector("[data-test='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read item names in the cart")
    public List<String> getItemNames() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".cart_list")));
        List<String> names = new ArrayList<>();
        for (WebElement item : driver.findElements(cartItems)) {
            names.add(item.findElement(itemName).getText());
        }
        return names;
    }

    @Step("Remove {name} from the cart")
    public CartPage remove(String name) {
        WebElement item = findItemByName(name);
        item.findElement(By.cssSelector("[data-test^='remove']")).click();
        wait.until(ExpectedConditions.invisibilityOf(item));
        return this;
    }

    @Step("Proceed to checkout")
    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }

    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        click(By.id("continue-shopping"));
        return new ProductsPage(driver);
    }

    private WebElement findItemByName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_list")));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems));
        for (WebElement item : driver.findElements(cartItems)) {
            if (item.findElement(itemName).getText().equals(name)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Item not found in cart: " + name);
    }
}