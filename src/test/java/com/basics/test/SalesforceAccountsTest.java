package com.basics.test;

import java.io.IOException;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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

public class SalesforceAccountsTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");
    
    private By accountsTabLocator = By.xpath("//a[contains(@class,'listRelatedObject accountBlock')]");
    private By newAccountBtnLocator = By.xpath("//input[contains(@value,'New')]");
    private By accountNameInputLocator = By.xpath("//div[contains(@class,'requiredInput')]//input[@id='acc2']");
    private By typeDropdownLocator = By.xpath("//select[contains(@name,'acc6')]");
    private By priorityDropdownLocator = By.xpath("//select[contains(@name,'00NgL00001zNIzu')]");
    private By saveBtnLocator = By.xpath("//td[@id='bottomButtonRow']//input[@value=' Save ']");
    
    private By createNewViewLinkLocator = By.xpath("//a[contains(text(),'Create New View')]");
    private By viewNameInputLocator = By.xpath("//input[contains(@name,'fname')]");
    private By viewUniqueNameInputLocator = By.xpath("//input[contains(@name,'devname')]");
    private By saveViewBtnLocator = By.xpath("//input[@value=' Save ' or @name='save']");
    private By viewDropdownLocator = By.xpath("//select[contains(@class,'title')]");
    private By viewDropdownIdLocator = By.xpath("//select[@id='fcf' and @name='fcf']");
    
    private By editLinkLocator = By.xpath("//a[contains(text(),'Edit')]");
    private By filterFieldDropdownLocator = By.xpath("//select[@class='column' and @id='fcol1']");
    private By filterOperatorDropdownLocator = By.xpath("//select[@class='operator' and @id='fop1']");
    private By filterValueInputLocator = By.xpath("//input[@name='fval1' and @title='Value 1']");
    private By availableFieldsDropdownLocator = By.xpath("//select[@id='colselector_select_0' and @name='colselector_select_0']");
    private By addFieldBtnLocator = By.xpath("//a[@id='colselector_select_0_right']");
    private By selectedFieldsDropdownLocator = By.xpath("//select[@id='duel_select_1']");

    private By mergeAccountsLinkLocator = By.xpath("//a[contains(text(),'Merge Accounts')]");
    private By searchInputLocator = By.xpath("//input[@name='srch' and @title='Find Accounts']");
    private By findAccountsBtnLocator = By.xpath("//input[@value='Find Accounts' and @title='Find Accounts']");
    private By nextBtnLocator = By.xpath("//div[@class='pbBottomButtons']//input[@value=' Next ']");
    private By mergeBtnLocator = By.xpath("//div[@class='pbTopButtons']//input[@value=' Merge ']");

    private By lastActivityLinkLocator = By.xpath("//a[contains(text(),'Accounts with last activity > 30 days')]");
    private By dateFieldDropdownLocator = By.xpath("//div[@id='ext-gen148']");
    private By fromDateIconLocator = By.id("ext-gen153");
    private By fromDateTodayBtnLocator = By.xpath("//button[text()='Today']");
    private By toDateIconLocator = By.id("ext-gen155");
    private By toDateTodayBtnLocator = By.xpath("//button[text()='Today']");
    private By saveReportBtnLocator = By.xpath("//button[@id='ext-gen50' and text()='Save']");
    private By reportNameInputLocator = By.xpath("//input[@name='reportName' and @type='text']");
    private By reportUniqueNameInputLocator = By.xpath("//input[@name='reportDevName' and @type='text']");
    private By saveAndRunReportBtnLocator = By.xpath("//button[text()='Save and Run Report']");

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
    public void createAccount_TC10() {
        testName = "createAccount_TC10";
        clickElement(accountsTabLocator, "Accounts Tab");
        Assert.assertTrue(driver.getTitle().contains("Accounts"), "Accounts page not displayed");

        clickElement(newAccountBtnLocator, "New Account Button");
        enterText(accountNameInputLocator, "BPriya", "Account Name");

        Select typeSelect = new Select(driver.findElement(typeDropdownLocator));
        typeSelect.selectByVisibleText("Technology Partner");

        Select prioritySelect = new Select(driver.findElement(priorityDropdownLocator));
        prioritySelect.selectByVisibleText("High");

        clickElement(saveBtnLocator, "Save Account");

        Assert.assertTrue(driver.getTitle().contains("BPriya"), "Account was not created successfully");
    }

    @Test
    public void createNewView_TC11() {
        testName = "createNewView_TC11";
        clickElement(accountsTabLocator, "Accounts Tab");
        clickElement(createNewViewLinkLocator, "Create New View");

        String uniqueSuffix = String.valueOf(Date.from(Instant.now()).getTime());
        String viewName = "priyah" + uniqueSuffix;
        String uniqueName = "Unique" + uniqueSuffix;

        enterText(viewNameInputLocator, viewName, "View Name");
        WebElement uniqueInput = driver.findElement(viewUniqueNameInputLocator);
        uniqueInput.clear();
        uniqueInput.sendKeys(uniqueName);
        clickElement(saveViewBtnLocator, "Save View");

        Select select = new Select(driver.findElement(viewDropdownLocator));
        String selectedView = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedView, viewName, "New view was not selected automatically.");
    }

    @Test
    public void editView_TC12() {
        testName = "editView_TC12";
        clickElement(accountsTabLocator, "Accounts Tab");
        clickElement(createNewViewLinkLocator, "Create New View");

        String uniqueSuffix = String.valueOf(Date.from(Instant.now()).getTime());
        String viewName = "ViewToEdit" + uniqueSuffix;
        
        enterText(viewNameInputLocator, viewName, "View Name");
        WebElement uniqueInput = driver.findElement(viewUniqueNameInputLocator);
        uniqueInput.clear();
        uniqueInput.sendKeys("UniqueEdit" + uniqueSuffix);
        clickElement(saveViewBtnLocator, "Save View");

        clickElement(editLinkLocator, "Edit Link");
        Assert.assertTrue(driver.getTitle().contains("Edit View"), "Edit View page not displayed");

        String newViewName = "EditedView" + uniqueSuffix;
        WebElement viewNameInput = driver.findElement(viewNameInputLocator);
        viewNameInput.clear();
        viewNameInput.sendKeys(newViewName);

        Select fieldSelect = new Select(driver.findElement(filterFieldDropdownLocator));
        fieldSelect.selectByVisibleText("Account Name");

        Select operatorSelect = new Select(driver.findElement(filterOperatorDropdownLocator));
        operatorSelect.selectByVisibleText("contains");

        WebElement valInput = driver.findElement(filterValueInputLocator);
        valInput.clear();
        valInput.sendKeys("a");

        Select availableSelect = new Select(driver.findElement(availableFieldsDropdownLocator));
        availableSelect.selectByVisibleText("Last Activity");
        clickElement(addFieldBtnLocator, "Add Field Button");

        clickElement(saveViewBtnLocator, "Save Edited View");

        Select select = new Select(driver.findElement(viewDropdownLocator));
        String selectedView = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedView, newViewName, "View name did not update after edit.");
    }

    @Test
    public void mergeAccounts_TC13() {
        testName = "mergeAccounts_TC13";
        clickElement(accountsTabLocator, "Accounts Tab");
        clickElement(mergeAccountsLinkLocator, "Merge Accounts");
        Assert.assertTrue(driver.findElement(By.xpath("//h1[contains(text(),'Merge My Accounts')]")).isDisplayed(),
                "Merge Accounts page not displayed");

        enterText(searchInputLocator, "acc", "Search Text");
        clickElement(findAccountsBtnLocator, "Find Accounts");

        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[contains(@id,'cid')]"));
        if (checkboxes.size() >= 2) {
            if (!checkboxes.get(0).isSelected()) checkboxes.get(0).click();
            if (!checkboxes.get(1).isSelected()) checkboxes.get(1).click();
        }
        clickElement(nextBtnLocator, "Next Button");
        clickElement(mergeBtnLocator, "Merge Button");
        
        driver.switchTo().alert().accept();

        Assert.assertTrue(driver.getTitle().contains("Accounts"), "Did not return to Accounts page after merge");
    }

    @Test
    public void createAccountReport_TC14() throws InterruptedException {
        testName = "createAccountReport_TC14";
        clickElement(accountsTabLocator, "Accounts Tab");
        clickElement(lastActivityLinkLocator, "Last Activity Report");
        Assert.assertTrue(driver.getTitle().contains("Unsaved Report"), "Report page not displayed");

        try {
            WebElement remindLater = driver.findElement(By.xpath("//input[@value='Remind Me Later']"));
            if (remindLater.isDisplayed()) {
                remindLater.click();
            }
        } catch (Exception e) {
            // ignore if not present
        }

        clickElement(dateFieldDropdownLocator, "Date Field Dropdown");
        WebElement option = driver.findElement(By.xpath("//div[contains(@class,'x-combo-list-item') and text()='Created Date']"));
        option.click();

        clickElement(fromDateIconLocator, "From Date Icon");
        clickElement(fromDateTodayBtnLocator, "From Date Today");

        clickElement(toDateIconLocator, "To Date Icon");
        clickElement(toDateTodayBtnLocator, "To Date Today");

        clickElement(saveReportBtnLocator, "Save Report");

        String reportName = "RR1" + Date.from(Instant.now()).getTime();
        String reportUniqueName = "UniqueReport" + Date.from(Instant.now()).getTime();

        enterText(reportNameInputLocator, reportName, "Report Name");
        WebElement devName = driver.findElement(reportUniqueNameInputLocator);
        devName.clear();
        devName.sendKeys(reportUniqueName);

        clickElement(saveAndRunReportBtnLocator, "Save and Run Report");

        Thread.sleep(5000);
        Assert.assertTrue(driver.getTitle().contains(reportName), "Report page title does not contain report name");
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
