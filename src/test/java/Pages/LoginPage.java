package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.Waitutils;

public class LoginPage {

    WebDriver driver;
    Waitutils waitUtils;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        waitUtils = new Waitutils(driver);
    }

    // Locators
    private By txtUsername = By.name("username");
    private By txtPassword = By.name("password");
    private By btnLogin = By.xpath("//button[@type='submit' and normalize-space()='Login']");

    // Actions
    public void enterUsername(String username) 
    {
    	waitUtils.waitForVisibility(txtUsername).sendKeys(username);
    }

    public void enterPassword(String password) {

        waitUtils
                .waitForVisibility(txtPassword)
                .sendKeys(password);
    }

    public void clickLogin() {

        waitUtils
                .waitForElementToBeClickable(btnLogin)
                .click();
    }

    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    public String getPageTitle() {
        waitUtils.waitForTitleToLoad();
        return driver.getTitle();
    }
}