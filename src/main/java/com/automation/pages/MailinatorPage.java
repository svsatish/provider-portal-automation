package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for Mailinator inbox interactions.
 */
public class MailinatorPage extends BasePage {
    @FindBy(id = "search-mobile")
    private WebElement inboxInput;

    @FindBy(xpath = "//button[contains(.,'Go!')]")
    private WebElement goButton;

    public MailinatorPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Search for a public Mailinator inbox by email prefix.
     * @param emailPrefix the part before @ in the email
     */
    public void searchInbox(String emailPrefix) {
        enterText(inboxInput, emailPrefix);
        click(goButton);
    }

    /**
     * Wait for the first email row to appear in the inbox.
     * @return the first email row WebElement
     */
    public WebElement waitForFirstEmail() {
        return wait.until(driver -> driver.findElement(By.cssSelector(".inbox-dataList .inbox-dataList-item")));
    }

    /**
     * Open the first email in the inbox.
     */
    public void openFirstEmail() {
        WebElement emailRow = waitForFirstEmail();
        emailRow.click();
    }

    /**
     * Get the confirmation link from the email body (assumes iframe for Mailinator message view).
     * @return the confirmation link as String, or null if not found
     */
    public String extractConfirmationLink() {
        // Switch to iframe containing the email body
        wait.until(driver -> driver.findElement(By.cssSelector("iframe#html_msg_body, iframe#msg_body")));
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe#html_msg_body, iframe#msg_body")));
        // Try to find the first link in the email body
        WebElement link = null;
        try {
            link = driver.findElement(By.cssSelector("a[href^='https://mycity.nyc.gov/']"));
        } catch (org.openqa.selenium.NoSuchElementException e) {
            // fallback: get any link
            try {
                link = driver.findElement(By.tagName("a"));
            } catch (org.openqa.selenium.NoSuchElementException ex) {
                driver.switchTo().defaultContent();
                return null;
            }
        }
        String href = link.getAttribute("href");
        driver.switchTo().defaultContent();
        return href;
    }
}
