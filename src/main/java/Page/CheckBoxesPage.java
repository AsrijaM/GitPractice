
package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckBoxesPage {

    WebDriver driver;

    By checkbox1 = By.xpath("(//input[@type='checkbox'])[1]");
    By checkbox2 = By.xpath("(//input[@type='checkbox'])[2]");

    public CheckBoxesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
    }

    public void selectCheckbox1() {
        WebElement checkbox = driver.findElement(checkbox1);

        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void selectCheckbox2() {
        WebElement checkbox = driver.findElement(checkbox2);

        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void deselectCheckbox1() {
        WebElement checkbox = driver.findElement(checkbox1);

        if (checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public boolean isCheckbox1Selected() {
        return driver.findElement(checkbox1).isSelected();
    }

    public boolean isCheckbox2Selected() {
        return driver.findElement(checkbox2).isSelected();
    }
}
