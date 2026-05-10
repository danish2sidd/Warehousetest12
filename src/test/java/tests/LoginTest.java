package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.LoginPage;


public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {

        // Launch browser
        driver = new ChromeDriver();

        // Open application
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Maximize browser
        driver.manage().window().maximize();

        // Initialize page object
        loginPage = new LoginPage(driver);
    }

    @Test
    public void verifyLogin() {

        // Perform login
        loginPage.login("admin", "admin123");

     // ✅ Proper Assertion - Validate the login was successful
        String expectedTitle = "OrangeHRM"; // Replace with your actual expected title/URL
        String actualTitle = loginPage.getPageTitle(); // Implement this in LoginPage

        Assert.assertEquals(actualTitle, expectedTitle, 
            "Login failed! Page title does not match.");
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        driver.quit();
    }
}