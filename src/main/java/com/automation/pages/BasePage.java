package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import java.io.ByteArrayInputStream;
import java.time.Duration;
import io.qameta.allure.Allure;

/**
 * BasePage provides common WebDriver setup, teardown, and utility methods for all page objects and tests.
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Initialize the BasePage with a WebDriver instance.
     * @param driver WebDriver instance
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Wait for an element to be visible.
     * @param element WebElement to wait for
     */
    protected void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for an element to be clickable.
     * @param element WebElement to wait for
     */
    protected void waitForClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Click an element after waiting for it to be clickable.
     * @param element WebElement to click
     */
    protected void click(WebElement element) {
        waitForClickable(element);
        element.click();
    }

    /**
     * Enter text into an element after waiting for it to be visible.
     * @param element WebElement to enter text into
     * @param text Text to enter
     */
    protected void enterText(WebElement element, String text) {
        waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Take a screenshot and attach to Allure report.
     * @param name Screenshot name
     */
    protected void takeScreenshot(String name) {
        if (driver instanceof TakesScreenshot) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
        }
    }

    /**
     * Call this in @AfterMethod to take screenshot on failure (for Allure).
     */
    protected void takeScreenshotOnFailure(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot("Failure - " + result.getName());
        }
    }

    /**
     * Setup method to initialize the Chrome WebDriver before each test.
     * Should be called from @BeforeMethod in test classes.
     */
    protected void setUpDriver() {
        driver = new org.openqa.selenium.chrome.ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Cleanup method to quit the WebDriver after each test.
     * Should be called from @AfterMethod in test classes.
     */
    protected void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}
