package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CheckoutCompletePage;
import pages.CheckoutInfoPage;
import pages.CheckoutOverviewPage;
import pages.LoginPage;
import utils.PriceReader;
import config.Config;

import java.util.List;

@Feature("Checkout")
public class CheckoutTest extends BaseTest {

    @DataProvider(name = "checkoutErrors", parallel = true)
    public Object[][] checkoutErrors() {
        return TestData.checkoutErrorRows();
    }

    @Test(dataProvider = "checkoutErrors", groups = "regression")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Leaving required checkout fields empty shows the exact error message")
    public void checkoutFormErrors(String first, String last, String zip, String expectedError) {
        String actualError = new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER)
                .addToCart(TestData.BACKPACK)
                .openCart()
                .checkout()
                .fill(first, last, zip)
                .continueExpectingError();

        Assert.assertEquals(actualError, expectedError,
                "Wrong checkout error for first='" + first + "', last='" + last + "', zip='" + zip + "'");
    }

    @Test(groups = "smoke")
    @Severity(SeverityLevel.BLOCKER)
    @Description("A full order computes item total, tax and total correctly and finishes")
    public void fullOrder() {
        CheckoutOverviewPage overview = new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER)
                .addToCart(TestData.BACKPACK)
                .addToCart(TestData.BIKE_LIGHT)
                .openCart()
                .checkout()
                .fill(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.ZIP)
                .continueToOverview();

        List<Double> prices = overview.getItemPrices();
        double expectedItemTotal = PriceReader.round2(prices.stream().mapToDouble(Double::doubleValue).sum());
        double expectedTax = PriceReader.round2(expectedItemTotal * Config.TAX_RATE);
        double expectedTotal = PriceReader.round2(expectedItemTotal + expectedTax);

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(PriceReader.round2(overview.getItemTotal()), expectedItemTotal,
                "Item total does not equal the sum of item prices");
        soft.assertEquals(PriceReader.round2(overview.getTax()), expectedTax,
                "Tax does not equal item total times tax rate");
        soft.assertEquals(PriceReader.round2(overview.getTotal()), expectedTotal,
                "Total does not equal item total plus tax");
        soft.assertAll();

        CheckoutCompletePage complete = overview.finish();
        Assert.assertEquals(complete.getHeader(), TestData.COMPLETE_HEADER,
                "Wrong completion message");
    }
}