package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathPractice {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open website
        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // 1. XPath using ID
        driver.findElement(By.xpath("//input[@id='user-name']"))
                .sendKeys("standard_user");

        // 2. XPath using Name
        driver.findElement(By.xpath("//input[@name='password']"))
                .sendKeys("secret_sauce");

        // 3. XPath using Class
        WebElement loginButton = driver.findElement(
                By.xpath("//input[contains(@class,'submit-button')]")
        );

        System.out.println("Login button identified");

        // 4. XPath using Contains
        WebElement username = driver.findElement(
                By.xpath("//input[contains(@id,'user')]")
        );

        System.out.println("Username: " + username.getAttribute("value"));

        // 5. XPath using Starts With
        WebElement usernameField = driver.findElement(
                By.xpath("//input[starts-with(@id,'user')]")
        );

        System.out.println("Starts-with locator working");

        // 6. XPath using Text
        String heading = driver.findElement(
                By.xpath("//div[text()='Swag Labs']")
        ).getText();

        System.out.println("Heading: " + heading);

        // 7. Click Login
        loginButton.click();

        Thread.sleep(5000);

        // Verify login
        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("inventory")) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        Thread.sleep(3000);
        Thread.sleep(5000);

        System.out.println("Login Successful!");
        System.out.println("Current URL: " + driver.getCurrentUrl());

        

        driver.quit();
    }
}