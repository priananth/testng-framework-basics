package com.basics.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {

    public void takeScreenShot(WebDriver driver, String testName) {
        TakesScreenshot screenshot = ((TakesScreenshot) driver);
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        Date currentDate = new Date();
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(currentDate);
        
        // Dynamic path configuration to screenshots directory
        String filepath = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + "automationscreenshots_" + testName + "_" + timestamp + ".png";
        
        File destFile = new File(filepath);
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
