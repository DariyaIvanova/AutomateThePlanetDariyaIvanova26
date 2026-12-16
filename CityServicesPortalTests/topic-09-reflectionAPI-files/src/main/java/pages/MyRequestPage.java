
package pages;

import annotations.PageUrl;
import models.RequestCsvRow;
import models.RequestRow;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

@PageUrl("/citizen/requests")
public class MyRequestPage extends BasePage {

    public MyRequestPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    private final By PRIORITY = By.xpath("(//div[@class='MuiBox-root css-1uthhvt']/div)[1]");
    private final By STATUS = By.xpath("(//div[@class='MuiBox-root css-1uthhvt']/div)[2]");
    private final By PRIORITY_FILTER = By.xpath("//*[@data-testid='cs-requests-priority-filter']//*[@role='combobox']");
    private final By PRIORITY_HIGH = By.xpath("//li[@role='option' and normalize-space(.)='High']");
    private final By PRIORITY_CELLS = By.xpath("//div[@role='row' and @data-id]/div[@data-field='priority']");
    private final By REQUEST_ROWS = By.xpath("//div[@role='row' and @data-id]");
    private final By EXPORT_BUTTON = By.xpath("//button[.//*[normalize-space()='Export'] or normalize-space()='Export']");
    private final By DOWNLOAD_CSV = By.xpath("//*[(@role='menuitem' or self::li) and contains(normalize-space(.), 'Download as CSV')]");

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
        By requestTitle = By.xpath("//*[normalize-space(text())='" + title + "']");
        wait.until(ExpectedConditions.elementToBeClickable(requestTitle)).click();
    }

    public void filterByHighPriority() {
        wait.until(ExpectedConditions.elementToBeClickable(PRIORITY_FILTER)).click();
        wait.until(ExpectedConditions.elementToBeClickable(PRIORITY_HIGH)).click();
    }

    public List<String> getRequestPriorities() {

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


    public List<RequestCsvRow> getRequestCsvRows() {

        List<RequestCsvRow> requests = new ArrayList<>();
        // Изчакваме редовете да се появят в таблицата
        // Изчакваме таблицата да съдържа 10 реда
        List<WebElement> rows = wait.until(driver -> {
            List<WebElement> foundRows = driver.findElements(REQUEST_ROWS);
            return foundRows.size() == 10 ? foundRows : null;
        });

        for (WebElement row : rows) {

            // Взимаме пълния Request ID от атрибута title
            String requestId = row.findElement(
                    By.xpath(".//div[@data-field='code']//div[@title]")
            ).getDomAttribute("title");

            // Взимаме заглавието на заявката
            String title = row.findElement(
                    By.xpath(".//div[@data-field='title']")
            ).getText();

            requests.add(new RequestCsvRow(requestId, title));
        }

        return requests;
    }




    public void exportToCsv() {

        // Отваряме менюто Export
        wait.until(ExpectedConditions.elementToBeClickable(EXPORT_BUTTON)).click();

        // Изчакваме менюто да се появи
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='menu']")
        ));

        // Изтегляме CSV файла
        wait.until(ExpectedConditions.elementToBeClickable(DOWNLOAD_CSV)).click();
    }



}
