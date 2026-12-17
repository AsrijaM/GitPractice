package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TagNameLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        // Locate Username using TagName
        List<WebElement> inputs =
                driver.findElements(By.tagName("input"));

        System.out.println("Total input elements: " + inputs.size());

        // Enter Username
        inputs.get(0).sendKeys("standard_user");

        // Enter Password
        inputs.get(1).sendKeys("secret_sauce");

        Thread.sleep(3000);

        // Locate buttons using TagName
        List<WebElement> buttons =
                driver.findElements(By.tagName("input"));

        buttons.get(2).click();

        Thread.sleep(5000);

        if (driver.getCurrentUrl().contains("inventory")) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

        driver.quit();
    }
}