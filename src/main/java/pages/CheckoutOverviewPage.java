package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.PriceReader;

import java.util.ArrayList;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    private final By itemPrice = By.cssSelector("[data-test='inventory-item-price']");
    private final By itemTotal = By.cssSelector(".summary_subtotal_label");
    private final By tax = By.cssSelector(".summary_tax_label");
    private final By total = By.cssSelector(".summary_total_label");
    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    @Step("Read item total")
    public double getItemTotal() {
        return PriceReader.read(text(itemTotal));
    }

    @Step("Read tax")
    public double getTax() {
        return PriceReader.read(text(tax));
    }

    @Step("Read order total")
    public double getTotal() {
        return PriceReader.read(text(total));
    }

    @Step("Read item prices")
    public List<Double> getItemPrices() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrice));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : driver.findElements(itemPrice)) {
            prices.add(PriceReader.read(element.getText()));
        }
        return prices;
    }

    @Step("Finish the order")
    public CheckoutCompletePage finish() {
        click(finishButton);
        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        return new CheckoutCompletePage(driver);
    }
}