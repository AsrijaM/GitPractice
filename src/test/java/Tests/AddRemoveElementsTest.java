
package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Page.AddRemoveElementsPage;

public class AddRemoveElementsTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);

        page.openPage();

        Thread.sleep(10000);

        // Test Case 1: Add one element
        page.clickAddElement();

        Thread.sleep(2000);

        System.out.println("After adding one element: "
                + page.getDeleteButtonCount());

        // Test Case 2: Add multiple elements
        page.clickAddElement();
        page.clickAddElement();

        Thread.sleep(2000);

        System.out.println("After adding three elements: "
                + page.getDeleteButtonCount());

        // Test Case 3: Delete one element
        page.clickDeleteElement();

        Thread.sleep(2000);

        System.out.println("After deleting one element: "
                + page.getDeleteButtonCount());

        driver.quit();
    }
}
