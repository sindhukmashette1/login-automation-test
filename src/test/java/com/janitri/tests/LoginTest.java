package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com/login"); // Replace with your app URL
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testLoginWithEmptyFieldsShowsError() {
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("invalid") || error.toLowerCase().contains("required"),
                "Error message should appear when logging in with empty fields");
    }

    @Test
    public void testInvalidLoginShowsError() {
        loginPage.enterUsername("wrongUser");
        loginPage.enterPassword("wrongPass");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.toLowerCase().contains("invalid") || error.toLowerCase().contains("incorrect"),
                "Error message should appear for invalid credentials");
    }

    @Test
    public void testValidLogin() {
        loginPage.enterUsername("validUser");
        loginPage.enterPassword("validPass");
        loginPage.clickLogin();
        // Replace with your successful login verification
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "User should be redirected to dashboard");
    }

    @Test
    public void testPasswordToggle() {
        loginPage.enterPassword("test123");
        String typeBefore = loginPage.getPasswordFieldType();
        loginPage.togglePasswordVisibility();
        String typeAfter = loginPage.getPasswordFieldType();
        Assert.assertNotEquals(typeBefore, typeAfter, "Password field type should change after toggling visibility");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
