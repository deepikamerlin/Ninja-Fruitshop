package data;

import org.testng.annotations.DataProvider;

public class TestData {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {

                {"test123@gmail.com", "Test@123"},
                {"test123@gmail.com", "wrong123"}
        };
    }
}