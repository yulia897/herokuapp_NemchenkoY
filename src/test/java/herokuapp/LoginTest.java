package herokuapp;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginTest extends BaseTest {

    @Override
    protected ChromeOptions configureOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-fullscreen");
        return options;
    }

    @Test
    public void loginAsTomsmith() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        var flash = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        var body = driver.findElement(By.tagName("body"));

        Assertions.assertTrue(flash.getText().contains("You logged into a secure area!"),
                "Должно появиться сообщение об успешном входе");
        Assertions.assertTrue(body.getText().contains("Logged in as tomsmith")
                        || body.getText().contains("Secure Area"),
                "Страница должна подтверждать вход как tomsmith");
    }
}
