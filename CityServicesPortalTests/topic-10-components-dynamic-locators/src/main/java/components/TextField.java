
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextField {

    private final WebDriver driver;
    private final By input;
    private final By error;
    private final By charCount;

    public TextField(WebDriver driver, String form, String field) {
        this.driver = driver;

        String root = "[data-testid='cs-" + form + "-" + field + "']";

        this.input = By.cssSelector(
                root + " input, " + root + " textarea:not([aria-hidden])"
        );

        this.error = By.cssSelector(
                "[data-testid='cs-" + form + "-error-" + field + "']"
        );

        this.charCount = By.cssSelector(
                "[data-testid='cs-" + form + "-char-count-" + field + "']"
        );
    }

    // Въвеждаме текст в полето
    public void type(String text) {
        WebElement element = driver.findElement(input);

        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.BACK_SPACE);
        element.sendKeys(text);

    }

    // Връщаме въведената стойност
    public String value() {
        return driver.findElement(input).getDomProperty("value");
    }

    // Връщаме съобщението за грешка
    public String errorText() {
        return driver.findElement(error).getText();
    }

    // Връщаме брояча на символите
    public String charCount() {
        return driver.findElement(charCount).getText();
    }


}
