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
import pages.LoginPage;

@Feature("Login")
public class LoginTest extends BaseTest {

    @DataProvider(name = "loginErrors", parallel = true)
    public Object[][] loginErrors() {
        return TestData.loginErrorRows();
    }

    @Test(groups = "smoke")
    @Severity(SeverityLevel.BLOCKER)
    @Description("A standard user can log in and reach the products page")
    public void validLogin() {
        new LoginPage(getDriver())
                .open()
                .loginAs(TestData.STANDARD_USER);

        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"),
                "Expected to land on inventory.html after login, but was: " + getDriver().getCurrentUrl());
    }

    @Test(dataProvider = "loginErrors", groups = "regression")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Invalid login attempts show the exact expected error message")
    public void loginErrors(String user, String password, String expectedError) {
        String actualError = new LoginPage(getDriver())
                .open()
                .loginExpectingError(user, password);

        Assert.assertEquals(actualError, expectedError,
                "Wrong error message for user '" + user + "'");
    }
}