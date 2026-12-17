
package org.example.session6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCommands {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open browser
        driver.manage().window().maximize();
        System.out.println("Browser opened successfully");

        Thread.sleep(3000);

        // Open Google
        driver.get("https://www.google.com");
        System.out.println("Google page opened");

        Thread.sleep(3000);

        // Get page title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        Thread.sleep(3000);

        // Get current URL
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);

        Thread.sleep(3000);

        // Minimize browser
        driver.manage().window().minimize();
        System.out.println("Browser minimized");

        Thread.sleep(3000);

        // Maximize browser
        driver.manage().window().maximize();
        System.out.println("Browser maximized");

        Thread.sleep(5000);

        // Close browser
        driver.quit();
        System.out.println("Browser closed successfully");
    }
}
