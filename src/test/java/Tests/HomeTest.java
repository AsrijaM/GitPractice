
package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Page.HomePage;

public class HomeTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        HomePage hp = new HomePage(driver);

        hp.openHomePage();

        Thread.sleep(2000);

        System.out.println("Page Title: " + hp.getHomePageTitle());

        System.out.println("Heading: " + hp.getHeading());

        hp.clickLoginLink();

        Thread.sleep(3000);

        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
}
