package tests;

import base.BaseTest;
import data.TestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import model.Product;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import pages.ProductsPage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Feature("Products")
public class ProductsTest extends BaseTest {

    @DataProvider(name = "sortOptions", parallel = true)
    public Object[][] sortOptions() {
        return TestData.sortOptionRows();
    }

    @DataProvider(name = "imageUsers", parallel = true)
    public Object[][] imageUsers() {
        return TestData.imageUserRows();
    }

    @Test(groups = "smoke")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Every product matches the business price list, and there are exactly 6 products")
    public void catalogMatches() {
        ProductsPage products = new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER);

        List<Product> onPage = products.getProducts();
        Map<String, Double> expected = TestData.expectedCatalog();
        SoftAssert soft = new SoftAssert();

        soft.assertEquals(onPage.size(), TestData.EXPECTED_PRODUCT_COUNT,
                "Wrong number of products on the page");

        for (Product product : onPage) {
            Double expectedPrice = expected.get(product.getName());
            soft.assertNotNull(expectedPrice, "Product not in price list: " + product.getName());
            if (expectedPrice == null) {
                continue;
            }
            soft.assertEquals(Double.valueOf(product.getPrice()), expectedPrice,
                    "Wrong price for " + product.getName());
        }

        soft.assertAll();
    }

    @Test(dataProvider = "sortOptions", groups = "regression")
    @Severity(SeverityLevel.CRITICAL)
    @Description("The order on the page matches the same sort done in Java")
    public void sorting(String option, Comparator<Product> comparator) {
        ProductsPage products = new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER)
                .sortBy(option);

        List<Product> actual = products.getProducts();
        List<Product> expected = new ArrayList<>(actual);
        expected.sort(comparator);

        Assert.assertEquals(toText(actual), toText(expected),
                "Wrong order after sorting by " + option);
    }

    @Test(dataProvider = "imageUsers", groups = "regression")
    @Severity(SeverityLevel.MINOR)
    @Description("Every product shows its own image, not a repeated one")
    public void productImages(String user) {
        ProductsPage products = new LoginPage(getDriver())
                .open()
                .loginAs(user);

        List<String> sources = products.getImageSources();
        Map<String, Long> counts = sources.stream()
                .collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()));

        SoftAssert soft = new SoftAssert();
        for (Map.Entry<String, Long> entry : counts.entrySet()) {
            soft.assertTrue(entry.getValue() == 1,
                    "User '" + user + "' sees the same image " + entry.getValue()
                            + " times: " + entry.getKey());
        }
        soft.assertAll();
    }

    private static List<String> toText(List<Product> products) {
        return products.stream()
                .map(Product::toString)
                .collect(Collectors.toList());
    }
}