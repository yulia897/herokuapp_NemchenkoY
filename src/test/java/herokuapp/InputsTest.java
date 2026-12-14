package herokuapp;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;

public class InputsTest extends BaseTest {

    @Override
    protected ChromeOptions configureOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        return options;
    }

    @Test
    public void inputAccepts42() {
        driver.get("https://the-internet.herokuapp.com/inputs");

        var input = driver.findElement(By.tagName("input"));
        input.clear();
        input.sendKeys("42");

        Assertions.assertEquals("42", input.getAttribute("value"),
                "Текст в поле ввода должен соответствовать введенному значению");
    }
}
