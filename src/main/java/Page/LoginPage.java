
package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    By user = By.id("username");
    By pass = By.id("password");
    By login = By.className("radius");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Username method
    public void enterUsername(String username) {
        driver.findElement(user).sendKeys(username);
    }

    // Password method
    public void enterPassword(String password) {
        driver.findElement(pass).sendKeys(password);
    }

    // Login button method
    public void clickLogin() {
        driver.findElement(login).click();
    }
}
