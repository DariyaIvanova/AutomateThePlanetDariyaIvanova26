
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MuiSelect {

    private final WebDriverWait wait;
    private final By dropdown;

    public MuiSelect(WebDriverWait wait, String testId) {
        this.wait = wait;
        this.dropdown = By.cssSelector("[data-testid='" + testId + "']");
    }

    // Избираме стойност от падащото меню
    public void select(String option) {

        wait.until(
                ExpectedConditions.elementToBeClickable(dropdown)
        ).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("li[data-value='" + option + "']")
        )).click();
    }
}
