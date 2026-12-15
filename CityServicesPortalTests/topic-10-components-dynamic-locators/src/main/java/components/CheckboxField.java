
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckboxField {

    private final WebDriver driver;
    private final By checkbox;

    public CheckboxField(WebDriver driver, String form, String field) {
        this.driver = driver;

        this.checkbox = By.cssSelector(
                "[data-testid='cs-" + form + "-" + field + "']"
        );
    }

    // Избираме checkbox-а само ако не е маркиран
    public void check() {
        WebElement element = driver.findElement(checkbox);

        WebElement input = element.findElement(
                By.cssSelector("input[type='checkbox']")
        );

        if (!input.isSelected()) {
            element.click();
        }
    }
}
