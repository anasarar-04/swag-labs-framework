package data;

import model.Product;
import org.testng.annotations.DataProvider;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class TestData {

    private TestData() {
    }

    // Users
    public static final String STANDARD_USER = "standard_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String WRONG_PASSWORD = "wrong_pass";

    // Products used in the cart and checkout tests
    public static final String BACKPACK = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    public static final String ONESIE = "Sauce Labs Onesie";

    // Customer details for checkout
    public static final String FIRST_NAME = "Sara";
    public static final String LAST_NAME = "Ali";
    public static final String ZIP = "12345";

    // Expected page text
    public static final String COMPLETE_HEADER = "Thank you for your order!";
    public static final int EXPECTED_PRODUCT_COUNT = 6;

    // Expected prices: the business price list
    public static Map<String, Double> expectedCatalog() {
        Map<String, Double> catalog = new LinkedHashMap<>();
        catalog.put("Sauce Labs Backpack", 29.99);
        catalog.put("Sauce Labs Bike Light", 9.99);
        catalog.put("Sauce Labs Bolt T-Shirt", 15.99);
        catalog.put("Sauce Labs Fleece Jacket", 49.99);
        catalog.put("Sauce Labs Onesie", 7.99);
        catalog.put("Test.allTheThings() T-Shirt (Red)", 15.99);
        return catalog;
    }

    @DataProvider(name = "loginErrors", parallel = true)
    public static Object[][] loginErrors() {
        return new Object[][]{
                {"", "", "Epic sadface: Username is required"},
                {STANDARD_USER, "", "Epic sadface: Password is required"},
                {STANDARD_USER, WRONG_PASSWORD,
                        "Epic sadface: Username and password do not match any user in this service"},
                {LOCKED_OUT_USER, "secret_sauce",
                        "Epic sadface: Sorry, this user has been locked out."}
        };
    }

    @DataProvider(name = "checkoutErrors", parallel = true)
    public static Object[][] checkoutErrors() {
        return new Object[][]{
                {"", "", "", "Error: First Name is required"},
                {FIRST_NAME, "", "", "Error: Last Name is required"},
                {FIRST_NAME, LAST_NAME, "", "Error: Postal Code is required"}
        };
    }

    @DataProvider(name = "sortOptions", parallel = true)
    public static Object[][] sortOptions() {
        return new Object[][]{
                {"Name (A to Z)", Comparator.comparing(Product::getName)},
                {"Name (Z to A)", Comparator.comparing(Product::getName).reversed()},
                {"Price (low to high)", Comparator.comparingDouble(Product::getPrice)},
                {"Price (high to low)", Comparator.comparingDouble(Product::getPrice).reversed()}
        };
    }

    @DataProvider(name = "imageUsers", parallel = true)
    public static Object[][] imageUsers() {
        return new Object[][]{
                {STANDARD_USER},
                {PROBLEM_USER}
        };
    }
}