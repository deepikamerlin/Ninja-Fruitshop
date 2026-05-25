package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class LoginPage extends BaseTest {

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By loginLink =
            By.linkText("Login");

    By email =
            By.id("input-email");

    By password =
            By.id("input-password");

    By loginBtn =
            By.xpath("//input[@value='Login']");

    By errorMessage =
            By.xpath("//div[contains(@class,'alert-danger')]");

    public void openLoginPage() {

        WaitUtils.waitForElement(myAccount).click();

        WaitUtils.waitForElement(loginLink).click();
    }

    public void login(String userEmail,
                      String userPassword) {

        WaitUtils.waitForElement(email)
                .clear();

        WaitUtils.waitForElement(email)
                .sendKeys(userEmail);

        WaitUtils.waitForElement(password)
                .clear();

        WaitUtils.waitForElement(password)
                .sendKeys(userPassword);

        WaitUtils.waitForElement(loginBtn).click();
    }

    public String getErrorMessage() {

        return WaitUtils.waitForElement(errorMessage)
                .getText();
    }
}