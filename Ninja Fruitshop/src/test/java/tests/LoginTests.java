package tests;

import base.BaseTest;
import listeners.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

@Listeners(TestListener.class)

public class LoginTests extends BaseTest {

    LoginPage loginPage = new LoginPage();

    HomePage homePage = new HomePage();

    RegisterPage registerPage =
            new RegisterPage();


    @Test(priority = 1)
    public void verifyRegistration() {

        registerPage.openRegisterPage();

        String email =
                "deepika"
                        + System.currentTimeMillis()
                        + "@gmail.com";

        registerPage.registerUser(email);

        Assert.assertTrue(
                registerPage.isRegistrationSuccess(),
                "Registration Failed");
    }


    @Test(priority = 2)
    public void verifyInvalidLogin() {

        loginPage.openLoginPage();

        loginPage.login(
                "wrong@gmail.com",
                "wrong123");

        Assert.assertTrue(
                loginPage.getErrorMessage()
                        .contains("Warning"),
                "Invalid login failed");
    }


    @Test(priority = 3)
    public void verifyValidLogin() {

        loginPage.openLoginPage();

        loginPage.login(
                "deepikatestautomation@gmail.com",
                "Test@12345");

        Assert.assertTrue(
                homePage.isUserLoggedIn(),
                "Valid Login Failed");
    }


    @Test(priority = 4)
    public void verifyRedirectAfterLogin() {

        loginPage.openLoginPage();

        loginPage.login(
                "deepikatestautomation@gmail.com",
                "Test@12345");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("account/account"),
                "User not redirected correctly after login");
    }
}