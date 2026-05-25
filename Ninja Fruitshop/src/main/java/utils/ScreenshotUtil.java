package utils;

import base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil extends BaseTest {

    public static void captureScreenshot(String testName)
            throws IOException {

        File src =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File dest =
                new File("screenshots/"
                        + testName + ".png");

        FileUtils.copyFile(src, dest);
    }
}