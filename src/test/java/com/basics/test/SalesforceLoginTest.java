package com.basics.test;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.basics.base.BaseTest;
import com.basics.base.ReadOTP;
import com.basics.utilities.PropertiesFile;
import com.basics.utilities.ScreenShot;

public class SalesforceLoginTest extends BaseTest {

    private String testName;
    private ScreenShot screenshot = new ScreenShot();

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("Login");
    private By errorMessageLocator = By.id("error");
    private By userNavLabelLocator = By.id("userNavLabel");
    private By rememberMeCheckboxLocator = By.id("rememberUn");
    private By emailFieldLocator = By.id("idcard-identity");
    private By forgotPasswordLinkLocator = By.id("forgot_password_link");
    private By forgotUsernameInputLocator = By.id("un");
    private By continueButtonLocator = By.id("continue");
    private By resetMsgLocator = By.xpath("//p[contains(text(),'sent you an email')]");
    private By pwdErrorMsgLocator = By.xpath("//div[contains(text(),'Error: Please check your username and password')]");
    private By verificationCodeInputLocator = By.id("smc");
    private By verifyButtonLocator = By.id("save");
    private By logoutLinkLocator = By.xpath("//a[contains(text(),'Logout')]");

    @BeforeMethod
    public void setupTest() {
        testName = "";
    }

    @Test
    public void navigateToSFDC_TC01_ErrorMessageForEmptyPassword() throws IOException {
        testName = "navigateToSFDC_TC01";
        goToUrl(PropertiesFile.getProperties("url"));
        
        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "", "Password Field");
        clickElement(loginButtonLocator, "Login Button");
        
        String expectedError = "Please enter your password";
        String actualError = getElementText(errorMessageLocator);
        Assert.assertTrue(actualError.contains(expectedError), "Error message did not match. Got: " + actualError);
    }

    @Test
    public void loginToSalesforce_TC02_WithOtp() throws Exception {
        testName = "loginToSalesforce_TC02";
        goToUrl(PropertiesFile.getProperties("url"));

        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "Priya@26", "Password Field");
        clickElement(loginButtonLocator, "Login Button");

        // Fetch and input OTP
        String otp = ReadOTP.getOTP();
        System.out.println("Using OTP: " + otp);

        enterText(verificationCodeInputLocator, otp, "Verification Code Field");
        clickElement(verifyButtonLocator, "Verify Button");

        Thread.sleep(5000);
        String labelText = getElementText(userNavLabelLocator);
        Assert.assertTrue(labelText.contains("Bharathipriya"), "Successful login failed. Nav label text: " + labelText);
    }

    @Test
    public void checkRememberMe_TC03() throws Exception {
        testName = "checkRememberMe_TC03";
        goToUrl(PropertiesFile.getProperties("url"));

        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "Priya@26", "Password Field");
        
        WebElement rememberMeCheckbox = driver.findElement(rememberMeCheckboxLocator);
        if (!rememberMeCheckbox.isSelected()) {
            rememberMeCheckbox.click();
        }

        clickElement(loginButtonLocator, "Login Button");

        String otp = ReadOTP.getOTP();
        enterText(verificationCodeInputLocator, otp, "Verification Code Field");
        clickElement(verifyButtonLocator, "Verify Button");

        Thread.sleep(5000);
        clickElement(userNavLabelLocator, "User Nav Menu");
        clickElement(logoutLinkLocator, "Logout Link");

        Thread.sleep(5000);
        String emailFieldText = getElementText(emailFieldLocator);
        Assert.assertEquals(emailFieldText, "bharathichandra94.6b1b35d71538@agentforce.com", "Username was not pre-populated after logout.");
        
        WebElement rememberMeCheckboxAfter = driver.findElement(rememberMeCheckboxLocator);
        Assert.assertTrue(rememberMeCheckboxAfter.isSelected(), "Remember Me checkbox was not selected.");
    }

    @Test
    public void forgetPassword_TC04A_ResetPasswordLinkSent() throws IOException {
        testName = "forgetPassword_TC04A";
        goToUrl(PropertiesFile.getProperties("url"));

        clickElement(forgotPasswordLinkLocator, "Forgot Password Link");
        enterText(forgotUsernameInputLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Input Field");
        clickElement(continueButtonLocator, "Continue Button");

        String expectedMsg = "We’ve sent you an email with a link to finish resetting your password.";
        String actualMsg = getElementText(resetMsgLocator);
        Assert.assertTrue(actualMsg.contains(expectedMsg), "Expected message not shown. Got: " + actualMsg);
    }

    @Test
    public void forgetPassword_TC04B_WrongPasswordErrorMessage() throws IOException {
        testName = "forgetPassword_TC04B";
        goToUrl(PropertiesFile.getProperties("url"));

        enterText(usernameLocator, "bharathichandra94.6b1b35d71538@agentforce.com", "Username Field");
        enterText(passwordLocator, "Priya", "Wrong Password");
        clickElement(loginButtonLocator, "Login Button");

        String expectedErrorMsg = "Please check your username and password";
        String actualErrorMsg = getElementText(pwdErrorMsgLocator);
        Assert.assertTrue(actualErrorMsg.contains(expectedErrorMsg), "Error message did not match. Got: " + actualErrorMsg);
    }

    @AfterMethod
    public void cleanupTest() {
        if (driver != null) {
            screenshot.takeScreenShot(driver, testName);
        }
    }
}
