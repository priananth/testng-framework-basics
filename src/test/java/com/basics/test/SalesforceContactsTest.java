package com.basics.test;

import java.io.IOException;
import java.time.Instant;
import java.util.Date;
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

public class SalesforceContactsTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");

    private By allTabsArrowLocator = By.className("allTabsArrow");
    private By contactsTabLocator = By.xpath("//a[contains(@class,'listRelatedObject contactBlock title')]");
    private By newContactBtnLocator = By.xpath("//input[@value=' New ' and @name='new' ]");
    private By firstNameInputLocator = By.xpath("//input[@id='name_firstcon2' and @name='name_firstcon2' ]");
    private By lastNameInputLocator = By.xpath("//input[@id='name_lastcon2' and @name='name_lastcon2' ]");
    private By accountNameInputLocator = By.xpath("//input[@id='con4' and @name='con4' ]");
    private By accountNameLookupIconLocator = By.xpath("//a[@id='con4_lkwgt' and @title='Account Name Lookup (New Window)' ]");
    private By saveBtnLocator = By.xpath("//td[@id='bottomButtonRow']//input[@value=' Save ']");
    private By saveAndNewBtnLocator = By.xpath("//td[@id='bottomButtonRow']//input[@value='Save & New']");
    private By createNewViewLinkLocator = By.xpath("//a[ text()='Create New View' ]");
    private By viewNameInputLocator = By.xpath("//input[@id='fname' and @name='fname' ]");
    private By viewUniqueNameInputLocator = By.xpath("//input[@id='devname' and @name='devname' ]");
    private By saveViewBtnLocator = By.xpath("//input[@value=' Save ' or @name='save']");
    private By cancelViewBtnLocator = By.xpath("(//input[@value='Cancel'])[2]");
    private By viewDropdownLocator = By.xpath("//select[@class='title']");
    private By viewDropdownFcfLocator = By.xpath("//select[@id='fcf' and @name='fcf']");
    private By errorMessageLocator = By.xpath("(//div[@class='errorMsg'])[1]");
    private By recentContactsDropdownLocator = By.xpath("//select[@id='hotlist_mode' and @name='hotlist_mode' ]");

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
    public void createContact_TC25() {
        testName = "createContact_TC25";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");
        clickElement(newContactBtnLocator, "New Contact Button");

        String lastName = "chandra";
        enterText(firstNameInputLocator, "Bharathy", "First Name");
        enterText(lastNameInputLocator, lastName, "Last Name");

        // Handle Account Lookup Window
        String parentWindowHandle = driver.getWindowHandle();
        clickElement(accountNameLookupIconLocator, "Account Name Lookup Icon");

        Set<String> allWindowHandles = driver.getWindowHandles();
        for (String handle : allWindowHandles) {
            if (!handle.equals(parentWindowHandle)) {
                driver.switchTo().window(handle);
                try {
                    driver.switchTo().frame("resultsFrame");
                    driver.findElement(By.xpath("//a[contains(@class,' dataCell ')]")).click();
                } catch (Exception e) {
                    try {
                        driver.findElement(By.xpath("//a[text()='Acc1']")).click();
                    } catch (Exception ex) {
                        System.out.println("Could not select account in lookup: " + ex.getMessage());
                    }
                }
                driver.switchTo().window(parentWindowHandle);
                break;
            }
        }

        clickElement(saveBtnLocator, "Save Button");
        Assert.assertTrue(driver.getTitle().contains(lastName), "Contact was not created successfully");
    }

    @Test
    public void createNewView_TC26() {
        testName = "createNewView_TC26";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");
        clickElement(createNewViewLinkLocator, "Create New View Link");

        String uniqueSuffix = String.valueOf(Date.from(Instant.now()).getTime());
        String viewName = "csample" + uniqueSuffix;
        String uniqueName = "Unique" + uniqueSuffix;

        enterText(viewNameInputLocator, viewName, "View Name");
        WebElement uniqueInput = driver.findElement(viewUniqueNameInputLocator);
        uniqueInput.clear();
        uniqueInput.sendKeys(uniqueName);
        clickElement(saveViewBtnLocator, "Save View");

        String selectedView = getSelectedView();
        Assert.assertEquals(selectedView, viewName, "New view was not selected automatically.");
    }

    @Test
    public void recentlyCreatedView_TC27() {
        testName = "recentlyCreatedView_TC27";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");

        Select select = new Select(driver.findElement(recentContactsDropdownLocator));
        select.selectByVisibleText("Recently Created");

        boolean isListed = false;
        try {
            isListed = driver.findElement(By.xpath("//tr[contains(@class,'dataRow')]//th//a[contains(text(),'chandra')]")).isDisplayed();
        } catch (Exception e) {
            isListed = false;
        }
        Assert.assertTrue(isListed, "Recently created contact not found in Recently Created view.");
    }

    @Test
    public void myContactsView_TC28() {
        testName = "myContactsView_TC28";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");

        Select select = new Select(driver.findElement(viewDropdownFcfLocator));
        select.selectByVisibleText("My Contacts");

        String selectedView = getSelectedView();
        Assert.assertEquals(selectedView, "My Contacts", "My Contacts view not selected.");
    }

    @Test
    public void viewContact_TC29() {
        testName = "viewContact_TC29";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");

        Select select = new Select(driver.findElement(recentContactsDropdownLocator));
        select.selectByVisibleText("Recently Created");

        String contactName = "chandra";
        driver.findElement(By.xpath("//a[text()='" + contactName + "']")).click();

        Assert.assertTrue(driver.getTitle().contains(contactName), "Contact details page not displayed.");
    }

    @Test
    public void createViewError_TC30() {
        testName = "createViewError_TC30";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");
        clickElement(createNewViewLinkLocator, "Create New View Link");

        String uniqueSuffix = String.valueOf(Date.from(Instant.now()).getTime());
        enterText(viewUniqueNameInputLocator, "EFGH" + uniqueSuffix, "Unique Name");
        clickElement(saveViewBtnLocator, "Save View");

        String errorMessage = getElementText(errorMessageLocator);
        Assert.assertEquals(errorMessage, "Error: You must enter a value", "Error message mismatch.");
    }

    @Test
    public void cancelCreateView_TC31() {
        testName = "cancelCreateView_TC31";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");
        clickElement(createNewViewLinkLocator, "Create New View Link");

        String uniqueSuffix = String.valueOf(Date.from(Instant.now()).getTime());
        String viewName = "ABCD" + uniqueSuffix;

        enterText(viewNameInputLocator, viewName, "View Name");
        enterText(viewUniqueNameInputLocator, "ABCD" + uniqueSuffix, "Unique Name");
        clickElement(cancelViewBtnLocator, "Cancel Button");

        boolean isViewPresent = false;
        try {
            Select select = new Select(driver.findElement(viewDropdownFcfLocator));
            for (WebElement option : select.getOptions()) {
                if (option.getText().equals(viewName)) {
                    isViewPresent = true;
                    break;
                }
            }
        } catch (Exception e) {
            isViewPresent = false;
        }
        Assert.assertFalse(isViewPresent, "View should not be created after cancelling.");
    }

    @Test
    public void saveAndNewContact_TC32() {
        testName = "saveAndNewContact_TC32";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(contactsTabLocator, "Contacts Tab");
        clickElement(newContactBtnLocator, "New Contact Button");

        enterText(firstNameInputLocator, "Bharathy", "First Name");
        enterText(lastNameInputLocator, "Indian", "Last Name");
        enterText(accountNameInputLocator, "Global Media", "Account Name");

        clickElement(saveAndNewBtnLocator, "Save & New Button");

        Assert.assertTrue(driver.getTitle().contains("New Contact"), "Did not navigate to New Contact page after Save & New.");
    }

    private String getSelectedView() {
        try {
            WebElement drop = driver.findElement(viewDropdownLocator);
            if (drop.isDisplayed()) {
                return new Select(drop).getFirstSelectedOption().getText();
            }
        } catch (Exception e) {
        }
        try {
            WebElement dropFcf = driver.findElement(viewDropdownFcfLocator);
            if (dropFcf.isDisplayed()) {
                return new Select(dropFcf).getFirstSelectedOption().getText();
            }
        } catch (Exception e) {
        }
        return "";
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
