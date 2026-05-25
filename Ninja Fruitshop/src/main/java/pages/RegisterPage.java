package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class RegisterPage extends BaseTest {

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By registerLink =
            By.linkText("Register");

    By firstName =
            By.id("input-firstname");

    By lastName =
            By.id("input-lastname");

    By email =
            By.id("input-email");

    By telephone =
            By.id("input-telephone");

    By password =
            By.id("input-password");

    By confirmPassword =
            By.id("input-confirm");

    By privacyPolicy =
            By.name("agree");

    By continueBtn =
            By.xpath("//input[@value='Continue']");

    By successMessage =
            By.xpath("//h1[contains(text(),'Your Account Has Been Created')]");

    public void openRegisterPage() {

        WaitUtils.waitForElement(myAccount).click();

        WaitUtils.waitForElement(registerLink).click();
    }

    public void registerUser(String mail) {

        WaitUtils.waitForElement(firstName)
                .sendKeys("Deepika");

        WaitUtils.waitForElement(lastName)
                .sendKeys("Merlin");

        WaitUtils.waitForElement(email)
                .sendKeys(mail);

        WaitUtils.waitForElement(telephone)
                .sendKeys("9876543210");

        WaitUtils.waitForElement(password)
                .sendKeys("Test@12345");

        WaitUtils.waitForElement(confirmPassword)
                .sendKeys("Test@12345");

        WaitUtils.waitForElement(privacyPolicy)
                .click();

        WaitUtils.waitForElement(continueBtn)
                .click();
    }

    public boolean isRegistrationSuccess() {

        return WaitUtils.waitForElement(successMessage)
                .isDisplayed();
    }
}