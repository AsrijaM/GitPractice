package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(2000);

        // Locate username
        WebElement username = driver.findElement(By.id("user-name"));

        // sendKeys()
        username.sendKeys("wrong_user");

        // clear()
        Thread.sleep(2000);
        username.clear();

        // sendKeys()
        username.sendKeys("standard_user");

        // Password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // isDisplayed()
        System.out.println("Username displayed: "
                + username.isDisplayed());

        // isEnabled()
        System.out.println("Username enabled: "
                + username.isEnabled());

        // getAttribute()
        System.out.println("Username ID: "
                + username.getAttribute("id"));

        // click()
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(10000);

        // getText()
        WebElement heading = driver.findElement(
                By.className("title"));

        System.out.println("Page heading: " + heading.getText());
        Thread.sleep(5000);

        System.out.println("Login Successful!");
        System.out.println("Current URL: " + driver.getCurrentUrl());

    
        

        driver.quit();
    }
}