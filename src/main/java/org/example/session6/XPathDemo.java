package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(2000);

        // Relative XPath
        driver.findElement(By.xpath("//input[@id='user-name']"))
              .sendKeys("standard_user");

        // XPath using Name
        driver.findElement(By.xpath("//input[@name='password']"))
              .sendKeys("secret_sauce");

        // XPath using Contains
        WebElement username = driver.findElement(
            By.xpath("//input[contains(@id,'user')]")
        );

        System.out.println("Username field: " +
                           username.getAttribute("id"));

        // XPath using Starts-with
        WebElement button = driver.findElement(
            By.xpath("//input[starts-with(@id,'login')]")
        );

        button.click();

        Thread.sleep(3000);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
}