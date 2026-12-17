package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // Locate Username using Name
        driver.findElement(By.name("user-name"))
                .sendKeys("standard_user");

        // Locate Password using Name
        driver.findElement(By.name("password"))
                .sendKeys("secret_sauce");

        Thread.sleep(3000);

        // Click Login button using Name
        driver.findElement(By.name("login-button")).click();

        Thread.sleep(5000);

        // Verify login
        if (driver.getCurrentUrl().contains("inventory")) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        Thread.sleep(3000);

        driver.quit();
    }
}