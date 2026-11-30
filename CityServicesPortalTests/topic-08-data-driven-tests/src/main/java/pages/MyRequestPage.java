package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;
import models.RequestRow;

public class MyRequestPage {

    private final WebDriver driver;
    private final WebDriverWait wait;


    public MyRequestPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private final By PRIORITY = By.xpath("(//div[@class='MuiBox-root css-1uthhvt']/div)[1]");
    private final By STATUS = By.xpath("(//div[@class='MuiBox-root css-1uthhvt']/div)[2]");
    private final By PRIORITY_FILTER = By.xpath("//*[@data-testid='cs-requests-priority-filter']//*[@role='combobox']");
    private final By PRIORITY_HIGH = By.xpath("//li[@role='option' and normalize-space(.)='High']");
    private final By PRIORITY_CELLS = By.xpath("//div[@role='row' and @data-id]/div[@data-field='priority']");
    private final By REQUEST_ROWS = By.xpath("//div[@role='row' and @data-id]");
/*
Намира клетка с data-field='priority'.
С ancestor:: намира реда, в който се намира клетката.
От този ред избира отново Priority клетката.
 */


    public String getRequestStatus() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(STATUS)).getText();
    }

    public String getRequestPriority() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PRIORITY)).getText();
    }

    public WebElement findRequest(String title) {

        By request = By.xpath("//*[normalize-space(text())='" + title + "']");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(request));
    }

    public void openRequest(String title) {

        By REQUEST_TITLE = By.xpath("//*[normalize-space(text())='" + title + "']");

        wait.until(ExpectedConditions.elementToBeClickable(REQUEST_TITLE)).click();
    }

    public void filterByHighPriority() {

        wait.until(ExpectedConditions.elementToBeClickable(PRIORITY_FILTER)).click();
        wait.until(ExpectedConditions.elementToBeClickable(PRIORITY_HIGH)).click();
    }

    public List<String> getRequestPriorities(){
        /*
        1. Намери всички редове в таблицата.
        2. Прочете приоритета от всеки ред.
        3. Върне списък от стойности като "High".
        4.След това в теста ще проверим всяка стойност:
         */

        List<String> priorities = new ArrayList<>();

        List<WebElement> elements = driver.findElements(PRIORITY_CELLS);

        for (WebElement element : elements) {
            priorities.add(element.getText());
        }

        return priorities;
    }
    public boolean isRequestPresent(String requestTitle) {

        By request = By.xpath(
                "//*[normalize-space(text())='" + requestTitle + "']"
        );

        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(request));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }


    public List<RequestRow> getRequestRows() {

        List<RequestRow> requests = new ArrayList<>();

        List<WebElement> rows = driver.findElements(REQUEST_ROWS);

        for (WebElement row : rows) {

            String title = row.findElement(
                    By.xpath(".//div[@data-field='title']")
            ).getText();

            String priority = row.findElement(
                    By.xpath(".//div[@data-field='priority']")
            ).getText();

            requests.add(new RequestRow(title, priority));
        }

        return requests;
    }
    /*
    Как работи?
- findElements(REQUEST_ROWS) намира редовете, които присъстват в DOM.
- for обхожда всеки намерен ред.
- .//div[@data-field='title'] извлича заглавието от текущия ред.
- .//div[@data-field='priority'] извлича приоритета от същия ред.
- new RequestRow(title, priority) създава обект с двете стойности.
- requests.add(...) добавя обекта в списъка.
- точката пред // означава, че Selenium търси вътре в конкретния row, а не сред всички редове на страницата
     */


}