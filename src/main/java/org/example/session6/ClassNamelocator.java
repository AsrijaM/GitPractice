package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // Username using ClassName
        driver.findElement(By.className("input_error"))
                .sendKeys("standard_user");

        // Password using ClassName
        driver.findElement(By.className("form_input"))
                .sendKeys("secret_sauce");

        Thread.sleep(3000);

        // Login button using ClassName
        driver.findElement(By.className("submit-button"))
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