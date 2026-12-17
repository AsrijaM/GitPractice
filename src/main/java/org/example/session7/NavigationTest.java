
package org.example.session7;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NavigationTest {

    public static void main(String[] args) throws InterruptedException {

        // Chrome options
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

        // Open Google
        driver.navigate().to("https://www.google.com");

        System.out.println("Google opened");
        Thread.sleep(5000);

        // Navigate to Amazon
        driver.navigate().to("https://www.amazon.in");

        System.out.println("Amazon opened");
        Thread.sleep(5000);

        // Go back
        driver.navigate().back();

        System.out.println("Moved back to Google");
        Thread.sleep(5000);

        // Go forward
        driver.navigate().forward();

        System.out.println("Moved forward to Amazon");
        Thread.sleep(5000);

        // Refresh page
        driver.navigate().refresh();

        System.out.println("Page refreshed");
        Thread.sleep(10000);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Close browser
        driver.quit();

        System.out.println("Browser closed successfully");
    }
}
