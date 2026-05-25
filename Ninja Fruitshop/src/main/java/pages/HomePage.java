package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class HomePage extends BaseTest {

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By logoutLink =
            By.linkText("Logout");

    By homeLogo =
            By.xpath("//img[@title='Your Store']");

    By accountBreadcrumb =
            By.xpath("//a[text()='Account']");

    // verify successful login
    public boolean isUserLoggedIn() {

        return WaitUtils.waitForElement(accountBreadcrumb)
                .isDisplayed();
    }

    // logout
    public void logout() {

        WaitUtils.waitForElement(myAccount).click();

        WaitUtils.waitForElement(logoutLink).click();
    }

    // redirect home page
    public boolean isHomePageDisplayed() {

        return WaitUtils.waitForElement(homeLogo)
                .isDisplayed();
    }
}