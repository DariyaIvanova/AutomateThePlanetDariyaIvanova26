
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ButtonField {

    private final By input;
    private final WebDriver driver;

    public ButtonField(WebDriver driver, String form, String field) {
        this.driver = driver;

        String root = "[data-testid='cs-" + form + "-" + field + "']";
        this.input = By.cssSelector(root);
    }

    // Натискаме бутона
    public void click() {
        driver.findElement(input).click();
    }
}
