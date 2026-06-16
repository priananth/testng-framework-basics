package com.basics.test;

import java.io.IOException;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.basics.base.BaseTest;
import com.basics.base.ReadOTP;
import com.basics.utilities.PropertiesFile;
import com.basics.utilities.ScreenShot;

public class SalesforceRandomTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");

    private By userNavLabelNameLocator = By.xpath("//a[contains(@class,'userMru')]");
    private By editProfilePenLocator = By.xpath("//a[@class='contactInfoLaunch editLink']");
    private By contactInfoFrameLocator = By.xpath("//iframe[@id='contactInfoContentId']");
    private By aboutTabLocator = By.xpath("//li[@id='aboutTab']//a");
    private By lastNameInputLocator = By.id("lastName");
    private By saveAllBtnLocator = By.xpath("//input[@value='Save All']");
    private By userNavLabelLocator = By.id("userNavLabel");
    
    private By customizeMyTabsBtnLocator = By.xpath("//input[@name='customize']");
    private By selectedTabsSelectLocator = By.id("duel_select_1");
    private By availableTabsSelectLocator = By.id("duel_select_0");
    private By removeBtnLocator = By.xpath("//img[@title='Remove']");
    private By addBtnLocator = By.xpath("//img[@title='Add']");
    private By saveBtnLocator = By.xpath("//input[@value=' Save ']");

    private By currentDateLinkLocator = By.className("pageDescription");
    private By subjectComboIconLocator = By.xpath("//a[contains(@title,'Combo (New Window)')]");
    private By endTimeSelectLocator = By.id("EndDateTime_time");
    private By recurrenceCheckboxLocator = By.id("IsRecurrence");
    private By weeklyRadioBtnLocator = By.id("rectypeftw");
    private By recursEveryInputLocator = By.id("wi");
    private By recurrenceEndDateInputLocator = By.id("RecurrenceEndDateOnly");
    private By allTabsArrowLocator = By.className("allTabsArrow");

    @BeforeMethod
    public void setupTest() throws IOException, Exception {
        testName = "";
        goToUrl(PropertiesFile.getProperties("url"));
        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "Priya@26", "Password Field");
        clickElement(loginButtonLocator, "Login Button");

        String otp = ReadOTP.getOTP();
        enterText(By.id("smc"), otp, "Verification Code");
        clickElement(By.id("save"), "Verify");
        Thread.sleep(5000);
    }

    @Test
    public void verifyProfile_TC33() {
        testName = "verifyProfile_TC33";
        clickElement(userNavLabelNameLocator, "User Navigation Label Name");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("profile") || currentUrl.contains("User"), "Profile page not displayed.");
    }

    @Test
    public void editProfile_TC34() {
        testName = "editProfile_TC34";
        clickElement(userNavLabelNameLocator, "User Navigation Label Name");
        
        clickElement(editProfilePenLocator, "Edit Profile Link");
        driver.switchTo().frame(driver.findElement(contactInfoFrameLocator));
        clickElement(aboutTabLocator, "About Tab");

        WebElement lastNameInput = driver.findElement(lastNameInputLocator);
        lastNameInput.clear();
        lastNameInput.sendKeys("ABCD");
        clickElement(saveAllBtnLocator, "Save All Button");
        driver.switchTo().defaultContent();

        String userMenuName = getElementText(userNavLabelLocator);
        Assert.assertTrue(userMenuName.contains("ABCD"), "Last name update not reflected in User Menu.");
    }

    @Test
    public void customizeTabs_TC35() {
        testName = "customizeTabs_TC35";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(customizeMyTabsBtnLocator, "Customize My Tabs");

        // Remove "Business Brands"
        Select select = new Select(driver.findElement(selectedTabsSelectLocator));
        select.selectByVisibleText("Business Brands");
        clickElement(removeBtnLocator, "Remove Button");
        clickElement(saveBtnLocator, "Save Button");

        // Navigate back to customize and check it's in available tabs
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(customizeMyTabsBtnLocator, "Customize My Tabs");

        Select selectAvailable = new Select(driver.findElement(availableTabsSelectLocator));
        boolean isRemoved = false;
        for (WebElement option : selectAvailable.getOptions()) {
            if (option.getText().equals("Business Brands")) {
                isRemoved = true;
                break;
            }
        }
        Assert.assertTrue(isRemoved, "Tab was not removed.");

        // Restore tab
        selectAvailable.selectByVisibleText("Business Brands");
        clickElement(addBtnLocator, "Add Button");
        clickElement(saveBtnLocator, "Save Button");
    }

    @Test
    public void createEvent_TC36() {
        testName = "createEvent_TC36";
        clickElement(userNavLabelNameLocator, "User Navigation Label Name");
        clickElement(currentDateLinkLocator, "Current Date Link");

        // Click Time slot 8:00 PM
        driver.findElement(By.xpath("//div[contains(@class,'hourRowLabel') and contains(text(),'8:00 PM')]")).click();

        // Subject Combo Box
        String parentWindow = driver.getWindowHandle();
        clickElement(subjectComboIconLocator, "Subject Combo Icon");

        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                try {
                    driver.findElement(By.xpath("//a[text()='Other']")).click();
                } catch (Exception e) {
                    driver.findElement(By.xpath("//li[@class='listItem4']/a")).click();
                }
                driver.switchTo().window(parentWindow);
                break;
            }
        }

        Select select = new Select(driver.findElement(endTimeSelectLocator));
        select.selectByVisibleText("9:00 PM");

        clickElement(saveBtnLocator, "Save Event Button");
    }

    @Test
    public void createRecurringEvent_TC37() {
        testName = "createRecurringEvent_TC37";
        clickElement(currentDateLinkLocator, "Current Date Link");

        // Click Time slot 4:00 PM
        driver.findElement(By.xpath("//div[contains(@class,'hourRowLabel') and contains(text(),'4:00 PM')]")).click();

        // Subject Combo Box
        String parentWindow = driver.getWindowHandle();
        clickElement(subjectComboIconLocator, "Subject Combo Icon");

        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                try {
                    driver.findElement(By.xpath("//a[text()='Other']")).click();
                } catch (Exception e) {
                    driver.findElement(By.xpath("//li[@class='listItem4']/a")).click();
                }
                driver.switchTo().window(parentWindow);
                break;
            }
        }

        Select select = new Select(driver.findElement(endTimeSelectLocator));
        select.selectByVisibleText("7:00 PM");

        clickElement(recurrenceCheckboxLocator, "Recurrence Checkbox");
        clickElement(weeklyRadioBtnLocator, "Weekly Radio Button");

        WebElement recursInput = driver.findElement(recursEveryInputLocator);
        recursInput.clear();
        recursInput.sendKeys("1");

        try {
            driver.findElement(By.xpath("//input[@id='16']")).click();
        } catch (Exception e) {
        }

        clickElement(recurrenceEndDateInputLocator, "Recurrence End Date Only Input");
        driver.findElement(By.xpath("//a[@class='calToday']")).click();

        clickElement(saveBtnLocator, "Save Event Button");
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
