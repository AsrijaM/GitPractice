
package Tests;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Page.LoginPage;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        // Chrome Options
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-save-password-bubble");

        // Launch Chrome
        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        LoginPage lp = new LoginPage(driver);

        String url = "https://the-internet.herokuapp.com/login";

        // Test Case 1: Correct username and password
        driver.get(url);
        lp.enterUsername("tomsmith");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 2: Wrong username
        driver.get(url);
        lp.enterUsername("wronguser");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 3: Wrong password
        driver.get(url);
        lp.enterUsername("tomsmith");
        lp.enterPassword("wrongpassword");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 4: Both wrong
        driver.get(url);
        lp.enterUsername("wronguser");
        lp.enterPassword("wrongpassword");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 5: Empty username
        driver.get(url);
        lp.enterUsername("");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 6: Empty password
        driver.get(url);
        lp.enterUsername("tomsmith");
        lp.enterPassword("");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 7: Both empty
        driver.get(url);
        lp.enterUsername("");
        lp.enterPassword("");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 8: Uppercase username
        driver.get(url);
        lp.enterUsername("TOMSMITH");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 9: Uppercase password
        driver.get(url);
        lp.enterUsername("tomsmith");
        lp.enterPassword("SUPERSECRETPASSWORD!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 10: Username with spaces
        driver.get(url);
        lp.enterUsername(" tomsmith ");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 11: Password with spaces
        driver.get(url);
        lp.enterUsername("tomsmith");
        lp.enterPassword(" SuperSecretPassword! ");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 12: Special characters
        driver.get(url);
        lp.enterUsername("@#$%");
        lp.enterPassword("@#$%");
        lp.clickLogin();
        Thread.sleep(3000);

        // Test Case 13: Numeric credentials
        driver.get(url);
        lp.enterUsername("123456");
        lp.enterPassword("123456");
        lp.clickLogin();
        Thread.sleep(3000);

        // Close browser
        driver.quit();

        System.out.println("All 13 test cases executed successfully");
    }
}
