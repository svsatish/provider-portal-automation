package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for the MyCity landing page.
 */
public class LandingPage extends BasePage {
    // Update locator to match a button (example: by id)
    @FindBy(xpath = "//button[@title='Create Account']")
    private WebElement createAccountButton;

    public LandingPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Clicks the Create Account button.
     */
    public void clickCreateAccount() {
        click(createAccountButton);
    }
}
