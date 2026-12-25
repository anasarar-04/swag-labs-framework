package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.List;

@Feature("Cart")
public class CartTest extends BaseTest {

    @Test(groups = "regression")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Adding and removing products keeps the cart badge and items in sync")
    public void addAndRemoveItems() {
        ProductsPage products = new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER)
                .addToCart(TestData.BACKPACK)
                .addToCart(TestData.BIKE_LIGHT)
                .addToCart(TestData.ONESIE);

        Assert.assertEquals(products.getCartBadgeCount(), 3,
                "Cart badge should show 3 after adding three products");

        CartPage cart = products.openCart();
        cart.remove(TestData.BIKE_LIGHT);

        List<String> items = cart.getItemNames();
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(items.size(), 2,
                "Cart should contain 2 items after removing Bike Light");
        soft.assertFalse(items.contains(TestData.BIKE_LIGHT),
                "Bike Light should be gone from the cart");
        soft.assertTrue(items.contains(TestData.BACKPACK),
                "Backpack should still be in the cart");
        soft.assertTrue(items.contains(TestData.ONESIE),
                "Onesie should still be in the cart");
        soft.assertAll();

        ProductsPage backToProducts = cart.continueShopping();
        Assert.assertEquals(backToProducts.getCartBadgeCount(), 2,
                "Cart badge should show 2 after removing Bike Light");
    }
}