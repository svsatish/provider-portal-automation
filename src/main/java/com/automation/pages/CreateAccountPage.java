package com.automation.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page object for the Create Account page.
 */
public class CreateAccountPage extends BasePage {
    @FindBy(id = "user_id")
    private WebElement emailInput;

    @FindBy(id = "confirm_user_id")
    private WebElement confirmEmailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "confirmPassword")
    private WebElement confirmPasswordInput;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "middleInitial")
    private WebElement middleInitialInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "termsOfUse")
    private WebElement termsCheckbox;

    @FindBy(id = "submitbtn")
    private WebElement createAccountButton;

    public CreateAccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    /**
     * Fill the create account form. Middle initial is optional.
     */
    public void fillAccountForm(String firstName, String middleInitial, String lastName, String email, String password) {
        enterText(emailInput, email);
        enterText(confirmEmailInput, email);
        enterText(passwordInput, password);
        enterText(confirmPasswordInput, password);
        enterText(firstNameInput, firstName);
        if (middleInitial != null && !middleInitial.isEmpty()) {
            enterText(middleInitialInput, middleInitial);
        }
        enterText(lastNameInput, lastName);
    }

    /**
     * Click on Accept terms checkbox
     */
    public void acceptTerms() {
        try {
            if (!termsCheckbox.isSelected()) {
                termsCheckbox.click();  // normal click
            }
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            // fallback to JS click if intercepted
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", termsCheckbox);
        }
    }

    /**
     * Clicks the Create Account button to submit the form.
     */
    public void submit() {
        click(createAccountButton);
    }
}
