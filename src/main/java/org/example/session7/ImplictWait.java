
package org.example.session7;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ImplictWait{

    public static void main(String[] args) throws InterruptedException {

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

        // Implicit Wait
        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        // Open website
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

        System.out.println("Website opened");

        Thread.sleep(3000);

        // Click Start button
        driver.findElement(By.cssSelector("#start button")).click();

        System.out.println("Start button clicked");

        // Wait for hidden element to become visible
        WebElement message =
                driver.findElement(By.cssSelector("#finish h4"));

        System.out.println("Result: " + message.getText());

        Thread.sleep(10000);

        driver.quit();

        System.out.println("Browser closed successfully");
    }
}
