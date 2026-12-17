package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(2000);

        // Username using ID
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Password using ID
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Login button using ID
        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(5000);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
}