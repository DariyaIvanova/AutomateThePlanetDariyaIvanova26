
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RadioGroup {

    private final WebDriver driver;
    private final String name;

    public RadioGroup(WebDriver driver, String name) {
        this.driver = driver;
        this.name = name;
    }
    //Конструкторът приема WebDriver и името на групата:RadioGroup priority = new RadioGroup(driver, "priority");
    //Методът choose() изгражда динамичен XPath според стойността:priority.choose("HIGH");
    //Така ще намери радио бутона с:<input name="priority" value="HIGH"> и ще натисне неговия label
    // Избираме радио бутон според подадената стойност


    public void choose(String value) {

        // locator-ok: [1] избира най-близкия родителски label
        By option = By.xpath("//input[@name='" + name + "' and @value='" + value + "']/ancestor::label[1]");

       // By invalidLocator = By.id(":r15:");
        WebElement radioButton = driver.findElement(option);
        radioButton.click();
    }

}
