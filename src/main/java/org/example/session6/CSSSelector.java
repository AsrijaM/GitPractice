package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // 1. CSS using ID
        driver.findElement(By.cssSelector("#user-name"))
                .sendKeys("standard_user");

        // 2. CSS using Attribute
        driver.findElement(By.cssSelector("[name='password']"))
                .sendKeys("secret_sauce");

        Thread.sleep(2000);

        // 3. CSS using Class
        driver.findElement(By.cssSelector(".submit-button"))
                .click();

        Thread.sleep(5000);

        // Verify login
        if (driver.getCurrentUrl().contains("inventory")) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        driver.quit();
    }
}