package com.basics.test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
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

public class SalesforceLeadsTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");

    private By allTabsArrowLocator = By.className("allTabsArrow");
    private By leadsTabLocator = By.xpath("//a[contains(@class,'listRelatedObject leadBlock title')]");
    private By leadsDropdownLocator = By.xpath("//select[@id='fcf' and @name='fcf' ]");
    private By goBtnLocator = By.xpath("//input[@value=' Go! ' and @name='go' ]");
    private By newLeadBtnLocator = By.xpath("//input[@value=' New ']");
    private By userNavLabelLocator = By.id("userNavLabel");
    private By logoutLinkLocator = By.xpath("//a[contains(text(),'Logout')]");
    private By firstNameInputLocator = By.xpath("//input[@id='name_firstlea2' and @name='name_firstlea2' ]");
    private By lastNameInputLocator = By.xpath("//input[@id='name_lastlea2' and @name='name_lastlea2' ]");
    private By companyNameInputLocator = By.xpath("//input[@id='lea3' and @name='lea3' ]");
    private By saveBtnLocator = By.xpath("//td[@id='bottomButtonRow']//input[@value=' Save ']");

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
    public void leadsTab_TC20() {
        testName = "leadsTab_TC20";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(leadsTabLocator, "Leads Tab");

        Assert.assertTrue(driver.getTitle().contains("Leads"), "Leads page not displayed");
    }

    @Test
    public void leadsDropdown_TC21() {
        testName = "leadsDropdown_TC21";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(leadsTabLocator, "Leads Tab");

        Select select = new Select(driver.findElement(leadsDropdownLocator));
        List<WebElement> options = select.getOptions();
        Assert.assertFalse(options.isEmpty(), "Leads dropdown is empty");
    }

    @Test
    public void defaultView_TC22() throws Exception {
        testName = "defaultView_TC22";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(leadsTabLocator, "Leads Tab");

        Select select = new Select(driver.findElement(leadsDropdownLocator));
        select.selectByVisibleText("Today's Leads");

        // Logout
        clickElement(userNavLabelLocator, "User Nav Menu");
        clickElement(logoutLinkLocator, "Logout");
        Thread.sleep(3000);

        // Login back in
        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "Priya@26", "Password Field");
        clickElement(loginButtonLocator, "Login Button");

        String otp = ReadOTP.getOTP();
        enterText(By.id("smc"), otp, "Verification Code");
        clickElement(By.id("save"), "Verify");
        Thread.sleep(5000);

        clickElement(leadsTabLocator, "Leads Tab");
        clickElement(goBtnLocator, "Go Button");

        Select finalSelect = new Select(driver.findElement(leadsDropdownLocator));
        String selectedView = finalSelect.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedView, "Today's Leads", "View selection did not persist after logout/login.");
    }

    @Test
    public void todaysLeads_TC23() {
        testName = "todaysLeads_TC23";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(leadsTabLocator, "Leads Tab");

        Select select = new Select(driver.findElement(leadsDropdownLocator));
        select.selectByVisibleText("Today's Leads");
        clickElement(goBtnLocator, "Go Button");

        Select finalSelect = new Select(driver.findElement(leadsDropdownLocator));
        String selectedView = finalSelect.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedView, "Today's Leads", "Today's Leads view not selected.");
    }

    @Test
    public void createLead_TC24() {
        testName = "createLead_TC24";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(leadsTabLocator, "Leads Tab");
        clickElement(newLeadBtnLocator, "New Lead Button");

        String lastName = "chandra";
        enterText(firstNameInputLocator, "Bharathy", "First Name");
        enterText(lastNameInputLocator, lastName, "Last Name");
        enterText(companyNameInputLocator, "ABCD", "Company Name");

        clickElement(saveBtnLocator, "Save Button");

        Assert.assertTrue(driver.getTitle().contains(lastName), "Lead was not created successfully");
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
