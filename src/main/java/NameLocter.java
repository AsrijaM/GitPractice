import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameLocator {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Thread.sleep(3000);

        WebElement username = driver.findElement(By.name("user-name"));

        username.sendKeys("standard_user");

        System.out.println("Usernam0000000e entered: " + username.getAttribute("value"));

        Thread.sleep(3000);

        WebElement password = driver.findElement(By.name("password"));

        password.sendKeys("secret_sauce");

        System.out.println("Password entered successfully");

        Thread.sleep(15000);

        // driver.quit();
    }
}