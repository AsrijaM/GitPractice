package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleIT {

    @Test
    public void verifyGoogle() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        System.out.println("Integration Test Executed");

        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}