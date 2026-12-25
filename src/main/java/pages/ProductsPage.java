package pages;

import model.Product;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;
import utils.PriceReader;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By itemName = By.cssSelector(".inventory_item_name");
    private final By itemPrice = By.cssSelector(".inventory_item_price");
    private final By itemImage = By.cssSelector("img.inventory_item_img");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read all products on the page")
    public List<Product> getProducts() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        List<WebElement> cards = driver.findElements(inventoryItems);
        List<Product> products = new ArrayList<>();
        for (WebElement card : cards) {
            String name = card.findElement(itemName).getText();
            double price = PriceReader.read(card.findElement(itemPrice).getText());
            products.add(new Product(name, price));
        }
        return products;
    }

    @Step("Sort products by {visibleText}")
    public ProductsPage sortBy(String visibleText) {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        new org.openqa.selenium.support.ui.Select(driver.findElement(sortDropdown))
                .selectByVisibleText(visibleText);
        return this;
    }

    @Step("Add {name} to cart")
    public ProductsPage addToCart(String name) {
        WebElement card = findCardByName(name);
        card.findElement(By.cssSelector("button")).click();
        return this;
    }

    @Step("Get cart badge count")
    public int getCartBadgeCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        } catch (org.openqa.selenium.TimeoutException e) {
            return 0;
        }
    }

    @Step("Get product image sources")
    public List<String> getImageSources() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemImage));
        List<String> sources = new ArrayList<>();
        for (WebElement img : driver.findElements(itemImage)) {
            sources.add(img.getAttribute("src"));
        }
        return sources;
    }

    @Step("Open the cart")
    public CartPage openCart() {
        click(cartLink);
        wait.until(ExpectedConditions.urlContains("cart.html"));
        return new CartPage(driver);
    }

    private WebElement findCardByName(String name) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        for (WebElement card : driver.findElements(inventoryItems)) {
            if (card.findElement(itemName).getText().equals(name)) {
                return card;
            }
        }
        throw new IllegalArgumentException("Product not found on page: " + name);
    }
}