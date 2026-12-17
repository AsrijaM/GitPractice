
package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Page.DropdownPage;

public class DropdownTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        DropdownPage page = new DropdownPage(driver);

        page.openPage();

        Thread.sleep(2000);

        // Test Case 1: Select Option 1
        page.selectOption1();

        System.out.println("Selected Option: "
                + page.getSelectedOption());

        Thread.sleep(2000);

        // Test Case 2: Select Option 2
        page.selectOption2();

        System.out.println("Selected Option: "
                + page.getSelectedOption());

        Thread.sleep(2000);

        driver.quit();
    }
}
