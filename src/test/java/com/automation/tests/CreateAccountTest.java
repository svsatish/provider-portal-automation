package com.automation.tests;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.automation.config.ConfigManager;
import com.automation.pages.BasePage;
import com.automation.pages.CreateAccountPage;
import com.github.javafaker.Faker;

import io.qameta.allure.Description;
import com.automation.pages.LandingPage;
import com.automation.pages.MailinatorPage;
import com.automation.pages.AccountConfirmationPage;

/**
 * Test class for creating a new account on MyCity and verifying the confirmation email using Mailinator.
 * Uses Selenium WebDriver for UI automation and Java Faker for test data generation.
 * Log4j is used for logging, and logs are attached to Allure reports.
 */
public class CreateAccountTest extends BasePage {
    private static final Logger logger = LogManager.getLogger(CreateAccountTest.class);
    private final Faker faker = new Faker();
    private String testEmail;
    private String testPassword;

    public CreateAccountTest() {
        super(null); // Will be initialized in setUp
    }

    /**
     * Setup method to initialize the Chrome WebDriver before each test.
     */
    @BeforeMethod
    public void setUp() {
        setUpDriver();
        logger.info("WebDriver initialized and browser window maximized");
    }

    /**
     * Test to create a new account and verify the confirmation email in Mailinator.
     * Steps:
     * 1. Navigate to MyCity portal
     * 2. Click on 'Create Account' link
     * 3. Fill in registration details using Faker
     * 4. Submit the form
     * 5. Verify confirmation page and success message
     * 6. Open Mailinator and check for the confirmation email
     */
    @Test(description = "Create account and verify email via Mailinator")
    @Description("Creates a new account on MyCity and verifies the confirmation email using Mailinator.")
    public void testCreateAccountAndVerifyEmail() {
        String mycityUrl = ConfigManager.get("mycityUrl");
        String mailinatorUrl = ConfigManager.get("mailinatorUrl");
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String middleInitial = "A";
        testEmail = (firstName + lastName + System.currentTimeMillis() + "@mailinator.com").toLowerCase();
        testPassword = faker.internet().password(8, 16);

        // Step 1: Navigate to MyCity
        driver.get(mycityUrl);
        logger.info("Navigated to MyCity: {}", mycityUrl);
        io.qameta.allure.Allure.addAttachment("Step 1", "Navigated to MyCity: " + mycityUrl);

        // Step 2: Click on create account button (via LandingPage)
        LandingPage landingPage = new LandingPage(driver);
        landingPage.clickCreateAccount();
        logger.info("Clicked on Create Account button");
        io.qameta.allure.Allure.addAttachment("Step 2", "Clicked on Create Account button");

        // Step 3: Fill in all details using faker
        CreateAccountPage createAccountPage = new CreateAccountPage(driver);
        createAccountPage.fillAccountForm(firstName, middleInitial, lastName, testEmail, testPassword);
        createAccountPage.acceptTerms();
        createAccountPage.submit();
        logger.info("Submitted account creation form for email: {}", testEmail);
        io.qameta.allure.Allure.addAttachment("Step 3", "Submitted account creation form for email: " + testEmail);

        // Step 3.5: Verify confirmation page is shown
        AccountConfirmationPage confirmationPage = new AccountConfirmationPage(driver);
        Assert.assertTrue(confirmationPage.isConfirmationHeadingDisplayed(), "Confirmation heading should be displayed");
        logger.info("Confirmation page heading displayed");
        io.qameta.allure.Allure.addAttachment("Step 3.5", "Confirmation page heading displayed");
        String successMsg = confirmationPage.getSuccessMessage();
        Assert.assertTrue(successMsg.contains("Welcome! Your account was created."), "Success message should be present");
        logger.info("Confirmation page success message: {}", successMsg);
        io.qameta.allure.Allure.addAttachment("Step 3.5", "Confirmation page success message: " + successMsg);

        // Step 4: Go to Mailinator
        driver.get(mailinatorUrl);
        logger.info("Navigated to Mailinator: {}", mailinatorUrl);
        io.qameta.allure.Allure.addAttachment("Step 4", "Navigated to Mailinator: " + mailinatorUrl);

        // Step 5: Enter the email in Mailinator inbox and hit Go (via MailinatorPage)
        MailinatorPage mailinatorPage = new MailinatorPage(driver);
        mailinatorPage.searchInbox(testEmail.split("@")[0]);
        logger.info("Searched for inbox: {}", testEmail);
        io.qameta.allure.Allure.addAttachment("Step 5", "Searched for inbox: " + testEmail);

        // Step 6: Wait for and open the confirmation email
        mailinatorPage.openFirstEmail();
        logger.info("Opened the first email in Mailinator inbox");
        io.qameta.allure.Allure.addAttachment("Step 6", "Opened the first email in Mailinator inbox");

        // Step 7: Extract and log the confirmation link
        String confirmationLink = mailinatorPage.extractConfirmationLink();
        Assert.assertNotNull(confirmationLink, "Confirmation link should be present in the email");
        logger.info("Extracted confirmation link: {}", confirmationLink);
        io.qameta.allure.Allure.addAttachment("Step 7", "Extracted confirmation link: " + confirmationLink);
    }

    /**
     * Cleanup method to quit the WebDriver after each test. Takes screenshot on failure.
     */
    @AfterMethod
    public void tearDown(ITestResult result) {
        takeScreenshotOnFailure(result);
        tearDownDriver();
        logger.info("Driver closed");
        io.qameta.allure.Allure.addAttachment("Teardown", "Driver closed");
    }
}
