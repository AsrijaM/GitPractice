
package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By heading = By.tagName("h1");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openHomePage() {
        driver.get("https://the-internet.herokuapp.com/");
    }

    public String getHomePageTitle() {
        return driver.getTitle();
    }

    public String getHeading() {
        return driver.findElement(heading).getText();
    }

    public void clickLoginLink() {
        driver.findElement(By.linkText("Form Authentication")).click();
    }
}
