package org.example.session6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/");

        Thread.sleep(3000);

        // LinkText
        driver.findElement(By.linkText("Add/Remove Elements"))
                .click();

        Thread.sleep(3000);

        driver.navigate().back();

        Thread.sleep(2000);

        // PartialLinkText
        driver.findElement(By.partialLinkText("Add/Remove"))
                .click();

        Thread.sleep(3000);

        System.out.println("LinkText and PartialLinkText completed!");

        driver.quit();
    }
}