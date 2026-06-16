package com.basics.base;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.basics.utilities.PropertiesFile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    protected WebDriver driver;

    public WebDriver getDriver() {
        return this.driver;
    }

    @BeforeMethod
    public void setUp() throws IOException {
        String browser = PropertiesFile.getProperties("browser");
        if (browser == null) {
            browser = "chrome";
        }
        
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public void goToUrl(String url) {
        System.out.println("Navigating to URL: " + url);
        driver.get(url);
    }

    public void enterText(By locator, String text, String fieldName) {
        System.out.println("Entering text in " + fieldName + ": " + text);
        WebElement element = waitForElementPresence(locator, 10);
        element.clear();
        element.sendKeys(text);
    }

    public void clickElement(By locator, String elementName) {
        System.out.println("Clicking element: " + elementName);
        waitForElementToBeClickable(locator, 10).click();
    }

    public String getElementText(By locator) {
        WebElement element = waitForElementPresence(locator, 10);
        String text = element.getText();
        System.out.println("Text retrieved: " + text);
        return text;
    }

    public WebElement waitForElementPresence(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}
