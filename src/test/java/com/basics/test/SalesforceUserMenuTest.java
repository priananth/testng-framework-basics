package com.basics.test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.basics.base.BaseTest;
import com.basics.base.ReadOTP;
import com.basics.utilities.PropertiesFile;
import com.basics.utilities.ScreenShot;

public class SalesforceUserMenuTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");
    private By userNavLabelLocator = By.id("userNavLabel");
    private By userNavMenuItemsLocator = By.xpath("//div[@id='userNav-menuItems']//a");
    private By myProfileOptionLocator = By.xpath("//a[contains(@title,'My Profile')]");
    private By myProfileEditLocator = By.xpath("//a[contains(@class,'contactInfoLaunch editLink')]");
    private By iframeLocator = By.id("contactInfoContentId");
    private By aboutTabLocator = By.xpath("//a[contains(text(),'About')]");
    private By lastNameInputLocator = By.id("lastName");
    private By saveAllBtnLocator = By.xpath("//input[contains(@value,'Save All')]");
    private By postLocator = By.xpath("//span[contains(text(),'Post')]");
    private By postIframeLocator = By.xpath("//iframe[contains(@class,'cke_wysiwyg_frame')]");
    private By postBodyLocator = By.xpath("//body");
    private By shareBtnLocator = By.xpath("//input[contains (@title,'Share')]");
    private By mySettingsOptionLocator = By.xpath("//a[contains(@title,'My Settings')]");
    private By personalLinkLocator = By.id("PersonalInfo_font");
    private By loginHistoryLinkLocator = By.id("LoginHistory_font");
    private By downloadHistoryLocator = By.xpath("//*[contains(text(),'Download login history for last six months')]");
    private By displayAndLayoutLinkLocator = By.id("DisplayAndLayout_font");
    private By customizeTabLocator = By.xpath("//span[contains(text(),'Customize My Tabs')]");
    private By customTabDropDownLocator = By.xpath("//select[contains(@name,'p4')]");
    private By availableTabDropDownLocator = By.xpath("//select[contains(@id,'duel_select_0')]");
    private By selectedTabsDropDownLocator = By.xpath("//select[contains(@id,'duel_select_1')]");
    private By rightArrowIconLocator = By.className("rightArrowIcon");
    private By saveBtnLocator = By.xpath("//input[contains(@value,'Save')]");
    private By emailSetupLinkLocator = By.id("EmailSetup_font");
    private By emailSettingsLinkLocator = By.xpath("//span[contains(text(),'My Email Settings')]");
    private By automaticBccLocator = By.xpath("//input[contains(@id,'auto_bcc1')]");
    private By calendarAndRemindersLocator = By.id("CalendarAndReminders_font");
    private By activityRemindersLocator = By.xpath("//span[contains(text(),'Activity Reminders')]");
    private By openTestRemainderLocator = By.id("testbtn");
    private By developerConsoleLocator = By.xpath("//a[contains(@title,'Developer Console')]");
    private By logoutLinkLocator = By.xpath("//a[contains(@title,'Logout')]");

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
    public void userMenuForUserNameDropdown_TC05() {
        testName = "userMenuForUserNameDropdown_TC05";
        clickElement(userNavLabelLocator, "User Navigation Label");

        List<WebElement> optionList = driver.findElements(userNavMenuItemsLocator);
        List<String> dropdownValues = new ArrayList<>();
        for (WebElement option : optionList) {
            dropdownValues.add(option.getText().trim());
        }

        List<String> expectedValues = Arrays.asList("My Profile", "My Settings", "Developer Console",
                "Switch to Lightning Experience", "Logout");

        Assert.assertEquals(dropdownValues, expectedValues, "User menu options mismatch.");
    }

    @Test
    public void myProfileOption_TC06() throws InterruptedException {
        testName = "myProfileOption_TC06";
        clickElement(userNavLabelLocator, "User Navigation Label");
        clickElement(myProfileOptionLocator, "My Profile");

        clickElement(myProfileEditLocator, "Edit Profile");
        
        // Switch to iframe
        driver.switchTo().frame(driver.findElement(iframeLocator));
        clickElement(aboutTabLocator, "About Tab");
        
        WebElement lastNameInput = driver.findElement(lastNameInputLocator);
        lastNameInput.clear();
        lastNameInput.sendKeys("Chandra");
        clickElement(saveAllBtnLocator, "Save All");

        driver.switchTo().defaultContent();
        Thread.sleep(3000);

        clickElement(postLocator, "Post Tab");
        driver.switchTo().frame(driver.findElement(postIframeLocator));
        WebElement postBody = driver.findElement(postBodyLocator);
        postBody.sendKeys("It's a good day to start learning....");

        driver.switchTo().defaultContent();
        
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(shareBtnLocator)).click().build().perform();
        System.out.println("Post shared successfully.");
    }

    @Test
    public void SelectMySettings_TC07() throws Exception {
        testName = "SelectMySettings_TC07";
        clickElement(userNavLabelLocator, "User Navigation Label");
        clickElement(mySettingsOptionLocator, "My Settings");

        clickElement(personalLinkLocator, "Personal Link");
        clickElement(loginHistoryLinkLocator, "Login History Link");
        clickElement(downloadHistoryLocator, "Download History");

        clickElement(displayAndLayoutLinkLocator, "Display and Layout");
        clickElement(customizeTabLocator, "Customize Tabs");

        Select customTab = new Select(driver.findElement(customTabDropDownLocator));
        customTab.selectByVisibleText("Salesforce Chatter");

        Select availableTab = new Select(driver.findElement(availableTabDropDownLocator));
        availableTab.selectByVisibleText("Reports");

        clickElement(rightArrowIconLocator, "Add Tab");
        clickElement(saveBtnLocator, "Save Customized Tabs");

        clickElement(emailSetupLinkLocator, "Email Setup");
        clickElement(emailSettingsLinkLocator, "My Email Settings");
        
        WebElement autoBcc = driver.findElement(automaticBccLocator);
        if (!autoBcc.isSelected()) {
            autoBcc.click();
        }
        clickElement(saveBtnLocator, "Save Email Settings");

        clickElement(calendarAndRemindersLocator, "Calendar & Reminders");
        clickElement(activityRemindersLocator, "Activity Reminders");
        clickElement(openTestRemainderLocator, "Open Test Reminder");

        // Verify window popup
        String mainWindowHandle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        boolean popupOpened = false;
        for (String handle : handles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                if (driver.getTitle().contains("Activity Reminders")) {
                    popupOpened = true;
                }
                driver.close();
            }
        }
        driver.switchTo().window(mainWindowHandle);
        Assert.assertTrue(popupOpened, "Activity Reminders popup did not open.");
    }

    @Test
    public void SelectDeveloperConsole_TC08() throws InterruptedException {
        testName = "SelectDeveloperConsole_TC08";
        clickElement(userNavLabelLocator, "User Navigation Label");
        clickElement(developerConsoleLocator, "Developer Console");

        String mainWindowHandle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        boolean consoleOpened = false;
        for (String handle : handles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                if (driver.getTitle().contains("Developer Console")) {
                    consoleOpened = true;
                }
                driver.close();
            }
        }
        driver.switchTo().window(mainWindowHandle);
        Assert.assertTrue(consoleOpened, "Developer Console did not open.");
    }

    @Test
    public void SelectLogout_TC09() throws InterruptedException {
        testName = "SelectLogout_TC09";
        clickElement(userNavLabelLocator, "User Navigation Label");
        clickElement(logoutLinkLocator, "Logout Link");

        Thread.sleep(3000);
        Assert.assertTrue(driver.getTitle().contains("Login | Salesforce"), "Logout failed: Page title is mismatch");
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
