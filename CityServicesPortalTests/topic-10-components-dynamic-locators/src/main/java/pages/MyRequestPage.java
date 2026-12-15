package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import components.Grid;

public class MyRequestPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Grid grid;


    public MyRequestPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.grid = new Grid(driver, "cs-citizen-requests-grid");
    }

    public WebElement row(String code) {

        // Намираме реда по Request ID чрез Grid компонента
        return grid.getRowByCode(code);
    }

    public void openDetailsByCode(String code) {

        // Намираме реда по Request ID
        WebElement requestRow = row(code);

        // Намираме клетката Title чрез Grid компонента
        WebElement title = grid.getCellByFieldName(requestRow, "title");

        // Отваряме заявката
        wait.until(ExpectedConditions.elementToBeClickable(title)).click();
    }


    public String getOpenedRequestCode() {

        // Прочитаме Request ID от страницата с подробностите
        By requestId = By.xpath(
                "//*[@data-testid='cs-request-detail-page']" +
                        "//p[starts-with(normalize-space(), 'Request ID:')]"
        );

        String text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(requestId)
        ).getText();

        return text.replace("Request ID:", "").trim();
    }



}