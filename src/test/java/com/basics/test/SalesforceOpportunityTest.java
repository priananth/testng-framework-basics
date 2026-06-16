package com.basics.test;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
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

public class SalesforceOpportunityTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");

    private By allTabsArrowLocator = By.className("allTabsArrow");
    private By opportunitiesTabLocator = By.xpath("//a[contains(@class,'listRelatedObject opportunityBlock title')]");
    private By opportunitiesDropdownLocator = By.xpath("//select[@id='fcf' and @name='fcf' ]");
    private By newOpportunityBtnLocator = By.xpath("//input[@value=' New ' and @name='new' ]");
    private By opportunityNameInputLocator = By.xpath("//input[@id='opp3' and @name='opp3' ]");
    private By accountNameInputLocator = By.xpath("//input[@id='opp4' and @name='opp4' ]");
    private By stageDropdownLocator = By.xpath("//select[@id='opp11' and @name='opp11' ]");
    private By closeDateLinkLocator = By.xpath("//span[@class='dateFormat']");
    private By probabilityInputLocator = By.xpath("//input[@id='opp12' and @name='opp12' ]");
    private By leadSourceDropdownLocator = By.xpath("//select[@id='opp6' and @name='opp6' ]");
    private By primaryCampaignSourceLookupLocator = By.xpath("//a[@id='opp17_lkwgt' and @title='Primary Campaign Source Lookup (New Window)' ]");
    private By saveBtnLocator = By.xpath("//td[@id='bottomButtonRow']//input[@value=' Save ']");
    private By opportunityPipelineLinkLocator = By.xpath("//a[text()='Opportunity Pipeline' ]");
    private By stuckOpportunitiesLinkLocator = By.xpath("//a[text()='Stuck Opportunities' ]");
    private By intervalDropdownLocator = By.xpath("//select[@id='quarter_q' and @name='quarter_q' ]");
    private By includeDropdownLocator = By.xpath("//select[@id='open' and @name='open' ]");
    private By runReportBtnLocator = By.xpath("//input[@value='Run Report']");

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
    public void opportunitiesDropdown_TC15() {
        testName = "opportunitiesDropdown_TC15";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(opportunitiesTabLocator, "Opportunities Tab");

        Select select = new Select(driver.findElement(opportunitiesDropdownLocator));
        List<WebElement> options = select.getOptions();
        List<String> actualValues = new ArrayList<>();
        for (WebElement option : options) {
            actualValues.add(option.getText());
        }

        List<String> expectedValues = Arrays.asList(
                "All Opportunities", "Closing Next Month", "Closing This Month",
                "My Opportunities", "New Last Week", "New This Week",
                "Opportunity Pipeline", "Private", "Recently Viewed Opportunities", "Won");

        Assert.assertTrue(actualValues.containsAll(expectedValues),
                "Dropdown does not contain all expected values. Actual: " + actualValues);
    }

    @Test
    public void createOpportunity_TC16() {
        testName = "createOpportunity_TC16";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(opportunitiesTabLocator, "Opportunities Tab");
        clickElement(newOpportunityBtnLocator, "New Opportunity Button");

        String oppName = "NewOpp" + Date.from(Instant.now()).getTime();
        String accName = "BPriya";

        enterText(opportunityNameInputLocator, oppName, "Opportunity Name");
        enterText(accountNameInputLocator, accName, "Account Name");

        Select stageSelect = new Select(driver.findElement(stageDropdownLocator));
        stageSelect.selectByVisibleText("Qualification");

        clickElement(closeDateLinkLocator, "Close Date Link");
        try {
            if (driver.findElements(By.xpath("//a[@class='calToday']")).size() > 0) {
                driver.findElement(By.xpath("//a[@class='calToday']")).click();
            }
        } catch (Exception e) {
        }

        WebElement probInput = driver.findElement(probabilityInputLocator);
        probInput.clear();
        probInput.sendKeys("10");

        Select leadSourceSelect = new Select(driver.findElement(leadSourceDropdownLocator));
        leadSourceSelect.selectByVisibleText("Partner Referral");

        // Handle Campaign Lookup
        String parentWindow = driver.getWindowHandle();
        clickElement(primaryCampaignSourceLookupLocator, "Primary Campaign Source Lookup Icon");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parentWindow)) {
                driver.switchTo().window(handle);
                try {
                    driver.switchTo().frame("resultsFrame");
                    driver.findElement(By.xpath("//a[contains(@class,' dataCell ')]")).click();
                } catch (Exception e) {
                    try {
                        driver.findElement(By.xpath("//tr[contains(@class,'dataRow')]//th//a")).click();
                    } catch (Exception ex) {
                        System.out.println("Could not select campaign in lookup window: " + ex.getMessage());
                    }
                }
                driver.switchTo().window(parentWindow);
                break;
            }
        }

        clickElement(saveBtnLocator, "Save Opportunity");
        Assert.assertTrue(driver.getTitle().contains(oppName), "Opportunity page title does not contain the new opportunity name.");
    }

    @Test
    public void opportunityPipelineReport_TC17() {
        testName = "opportunityPipelineReport_TC17";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(opportunitiesTabLocator, "Opportunities Tab");
        clickElement(opportunityPipelineLinkLocator, "Opportunity Pipeline Link");

        Assert.assertTrue(driver.getTitle().contains("Opportunity Pipeline"), "Opportunity Pipeline page not displayed.");
    }

    @Test
    public void stuckOpportunitiesReport_TC18() {
        testName = "stuckOpportunitiesReport_TC18";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(opportunitiesTabLocator, "Opportunities Tab");
        clickElement(stuckOpportunitiesLinkLocator, "Stuck Opportunities Link");

        Assert.assertTrue(driver.getTitle().contains("Stuck Opportunities"), "Stuck Opportunities page not displayed.");
    }

    @Test
    public void quarterlySummaryReport_TC19() {
        testName = "quarterlySummaryReport_TC19";
        clickElement(allTabsArrowLocator, "All Tabs Arrow");
        clickElement(opportunitiesTabLocator, "Opportunities Tab");

        Select intervalSelect = new Select(driver.findElement(intervalDropdownLocator));
        intervalSelect.selectByVisibleText("Current FQ");

        Select includeSelect = new Select(driver.findElement(includeDropdownLocator));
        includeSelect.selectByVisibleText("All Opportunities");

        try {
            WebElement runBtn = driver.findElement(runReportBtnLocator);
            if (runBtn.isDisplayed()) {
                runBtn.click();
            }
        } catch (Exception e) {
        }

        Assert.assertTrue(driver.getTitle().contains("Opportunities"), "Opportunities page not displayed after summary selection.");
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
            driver.quit();
        }
    }
}
