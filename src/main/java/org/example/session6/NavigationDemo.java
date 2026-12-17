package org.example.session6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open Google
        driver.get("https://www.google.com");

        Thread.sleep(3000);

        // Navigate to Amazon
        driver.navigate().to("https://www.amazon.in");

        Thread.sleep(3000);

        // Go back
        driver.navigate().back();

        Thread.sleep(3000);

        // Go forward
        driver.navigate().forward();

        Thread.sleep(3000);

        // Refresh page
        driver.navigate().refresh();

        Thread.sleep(3000);

        driver.quit();
    }
}