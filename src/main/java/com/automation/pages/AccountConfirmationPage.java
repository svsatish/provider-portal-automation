package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for the account confirmation page after account creation.
 */
public class AccountConfirmationPage extends BasePage {
    @FindBy(id = "page-heading")
    private WebElement heading;

    @FindBy(css = ".alert-success strong")
    private WebElement successMessage;

    public AccountConfirmationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Returns true if the confirmation heading is displayed and correct.
     */
    public boolean isConfirmationHeadingDisplayed() {
        return heading.isDisplayed() && heading.getText().contains("Confirmation Email Sent");
    }

    /**
     * Returns the success message text.
     */
    public String getSuccessMessage() {
        return successMessage.getText();
    }
}
