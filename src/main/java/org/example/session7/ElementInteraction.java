
package org.example.session7;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ElementInteraction {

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

        WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // Open Login Page
        driver.get("https://the-internet.herokuapp.com/login");

        System.out.println("Login page opened");

        Thread.sleep(5000);

        // Enter Username
        WebElement username = driver.findElement(By.id("username"));

        username.sendKeys("tomsmith");

        System.out.println("Username entered successfully");

        Thread.sleep(3000);

        // Enter Password
        WebElement password = driver.findElement(By.id("password"));

        password.sendKeys("SuperSecretPassword!");

        System.out.println("Password entered successfully");

        Thread.sleep(3000);

        // Check Login Button
        WebElement loginButton =
                driver.findElement(By.cssSelector("button[type='submit']"));

        System.out.println("Button Displayed: " +
                loginButton.isDisplayed());

        System.out.println("Button Enabled: " +
                loginButton.isEnabled());

        Thread.sleep(3000);

        // Click Login Button
        loginButton.click();

        System.out.println("Login button clicked");

        Thread.sleep(5000);

        // Get Success Message
        WebElement message = driver.findElement(By.id("flash"));

        System.out.println("Login Result: " + message.getText());

        Thread.sleep(5000);

        driver.quit();

        System.out.println("Browser closed successfully");
    }
}
