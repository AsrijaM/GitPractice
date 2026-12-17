
package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddRemoveElementsPage {

    WebDriver driver;

    By addButton = By.xpath("//button[text()='Add Element']");
    By deleteButton = By.className("added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
    }

    public void clickAddElement() {
        driver.findElement(addButton).click();
    }

    public void clickDeleteElement() {
        driver.findElement(deleteButton).click();
    }

    public int getDeleteButtonCount() {
        return driver.findElements(deleteButton).size();
    }
}
