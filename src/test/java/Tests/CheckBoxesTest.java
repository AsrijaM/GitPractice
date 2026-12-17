
package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Page.CheckBoxesPage;

public class CheckBoxesTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        CheckBoxesPage page = new CheckBoxesPage(driver);

        page.openPage();

        Thread.sleep(2000);

        // Test Case 1: Select Checkbox 1
        page.selectCheckbox1();

        System.out.println("Checkbox 1 Selected: "
                + page.isCheckbox1Selected());

        Thread.sleep(2000);

        // Test Case 2: Select Checkbox 2
        page.selectCheckbox2();

        System.out.println("Checkbox 2 Selected: "
                + page.isCheckbox2Selected());

        Thread.sleep(2000);

        // Test Case 3: Deselect Checkbox 1
        page.deselectCheckbox1();

        System.out.println("Checkbox 1 After Deselect: "
                + page.isCheckbox1Selected());

        Thread.sleep(2000);

        driver.quit();
    }
}
