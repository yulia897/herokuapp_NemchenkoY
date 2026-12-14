package herokuapp;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DialogTest extends BaseTest {

    @Override
    protected ChromeOptions configureOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--kiosk");
        return options;
    }

    @Test
    public void modalDialogOpens() {
        driver.get("https://the-internet.herokuapp.com/dialog");

        driver.findElement(By.xpath("//button[normalize-space()='Open modal dialog']")).click();

        var modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("dialog[open]")));

        Assertions.assertTrue(modal.isDisplayed(), "Модальное окно должно быть открыто");
        Assertions.assertTrue(modal.getText().contains("Modal dialog"),
                "Открытое окно должно быть модальным диалогом");
    }
}
