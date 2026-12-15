
package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

//- root ограничава търсенето до конкретната таблица.
//- getRowByCode(code) намира реда с точния Request ID.
//- getCellByFieldName(row, fieldName) намира клетка само в този ред.
//- Не използваме позиционни индекси или генерирани CSS класове.

public class Grid {

    private final WebDriver driver;
    private final By root;

    public Grid(WebDriver driver, String testId) {
        this.driver = driver;
        this.root = By.cssSelector("[data-testid='" + testId + "']");
    }

    // Намираме реда по точния Request ID
    public WebElement getRowByCode(String code) {

        By row = By.xpath(
                ".//div[@role='row' and @data-id]" +
                        "[.//div[@data-field='code' and normalize-space()='" + code + "']]"
        );

        return driver.findElement(root).findElement(row);
    }

    // Намираме клетка по името на колоната
    public WebElement getCellByFieldName(WebElement row, String fieldName) {

        return row.findElement(
                By.cssSelector("[data-field='" + fieldName + "']")
        );
    }

}
