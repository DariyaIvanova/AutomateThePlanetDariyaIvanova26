
package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewRequestPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NewRequestPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private final By TITLE = By.xpath("//*[@data-testid='cs-new-request-title']//input");
    private final By DESCRIPTION = By.xpath("//*[@data-testid='cs-new-request-description']//textarea");
    private final By CATEGORY = By.xpath("//*[@data-testid='cs-new-request-category']");

    private final By HIGH_PRIORITY = By.xpath("//input[@name='priority' and @value='HIGH']/ancestor::label[1]");
    private final By URGENT_PRIORITY = By.xpath("//input[@name='priority' and @value='URGENT']/ancestor::label[1]");

    private final By STREET = By.xpath("//*[@data-testid='cs-new-request-street-address']//input");
    private final By CITY = By.xpath("//*[@data-testid='cs-new-request-city']//input");
    private final By POSTAL_CODE = By.xpath("//*[@data-testid='cs-new-request-postal-code']//input");
    private final By LOCATION = By.xpath("//*[@data-testid='cs-new-request-location-text']//input");

    private final By EMAIL = By.xpath("//*[@data-testid='cs-new-request-email']//input");
    private final By PHONE = By.xpath("//*[@data-testid='cs-new-request-phone']//input");

    private final By AGREE_TERMS = By.xpath("//*[@data-testid='cs-new-request-agree-terms']");
    private final By SUCCESS = By.xpath("//*[@data-testid='cs-form-submit-success']");
    private final By ERROR = By.xpath("//*[@data-testid='cs-form-submit-error']");
    private final By WIZARD = By.xpath("//*[@data-testid='cs-new-request-wizard']");

    private final By NEXT = By.xpath("//button[@data-testid='cs-new-request-wizard-next']");
    private final By SUBMIT = By.xpath("//button[@data-testid='cs-new-request-wizard-submit']");
    private final By BACK = By.xpath("//button[@data-testid='cs-new-request-wizard-back']");


    public void fillBasicInformation(String title,
                                     String description,
                                     String category,
                                     String priority) {

        WebElement titleField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(TITLE)
        );

        titleField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        titleField.sendKeys(Keys.BACK_SPACE);
        titleField.sendKeys(title);

        Assertions.assertEquals(
                title,
                titleField.getDomProperty("value"),
                "Title field contains an incorrect value"
        );

        WebElement descriptionField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(DESCRIPTION)
        );

        descriptionField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        descriptionField.sendKeys(Keys.BACK_SPACE);
        descriptionField.sendKeys(description);

        Assertions.assertEquals(
                description,
                descriptionField.getDomProperty("value"),
                "Description field contains an incorrect value"
        );

        wait.until(ExpectedConditions.elementToBeClickable(CATEGORY)).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@data-value='" + category + "']")
        )).click();

        By priorityLocator;

        if (priority.equals("HIGH")) {
            priorityLocator = HIGH_PRIORITY;
        } else if (priority.equals("URGENT")) {
            priorityLocator = URGENT_PRIORITY;
        } else {
            throw new IllegalArgumentException("Unsupported priority: " + priority);
        }

        WebElement priorityElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(priorityLocator)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                priorityElement
        );

        wait.until(ExpectedConditions.elementToBeClickable(priorityLocator)).click();

        wait.until(ExpectedConditions.elementToBeClickable(NEXT)).click();
    }

    public void fillBasicInformation(String title,
                                     String description,
                                     String category) {

        fillBasicInformation(title, description, category, "HIGH");
    }



    public void fillLocationDetails(String street, String city,
                                    String postalCode, String location) {

        WebElement streetField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(STREET)
        );

        streetField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        streetField.sendKeys(Keys.BACK_SPACE);
        streetField.sendKeys(street);

        Assertions.assertEquals(
                street,
                streetField.getDomProperty("value"),
                "Street field contains an incorrect value"
        );

        WebElement cityField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(CITY)
        );

        cityField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        cityField.sendKeys(Keys.BACK_SPACE);
        cityField.sendKeys(city);

        Assertions.assertEquals(
                city,
                cityField.getDomProperty("value"),
                "City field contains an incorrect value"
        );

        WebElement postalCodeField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(POSTAL_CODE)
        );

        postalCodeField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        postalCodeField.sendKeys(Keys.BACK_SPACE);
        postalCodeField.sendKeys(postalCode);

        Assertions.assertEquals(
                postalCode,
                postalCodeField.getDomProperty("value"),
                "Postal code field contains an incorrect value"
        );

        WebElement locationField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(LOCATION)
        );

        locationField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        locationField.sendKeys(Keys.BACK_SPACE);
        locationField.sendKeys(location);

        Assertions.assertEquals(
                location,
                locationField.getDomProperty("value"),
                "Location field contains an incorrect value"
        );

        wait.until(ExpectedConditions.elementToBeClickable(NEXT)).click();
    }


    public void fillContactInformation(String email, String phone) {

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(EMAIL)
        );

        emailField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        emailField.sendKeys(Keys.BACK_SPACE);
        emailField.sendKeys(email);

        Assertions.assertEquals(
                email,
                emailField.getDomProperty("value"),
                "Email field contains an incorrect value"
        );

        WebElement phoneField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(PHONE)
        );

        phoneField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        phoneField.sendKeys(Keys.BACK_SPACE);
        phoneField.sendKeys(phone);

        Assertions.assertEquals(
                phone,
                phoneField.getDomProperty("value"),
                "Phone field contains an incorrect value"
        );

        wait.until(ExpectedConditions.elementToBeClickable(NEXT)).click();
    }





    public void fillAdditionalDetails() {

        WebElement agreeTerms = wait.until(
                ExpectedConditions.elementToBeClickable(AGREE_TERMS)
        );

        WebElement checkbox = agreeTerms.findElement(
                By.xpath(".//input[@type='checkbox']")
        );

        if (!checkbox.isSelected()) {
            agreeTerms.click();
        }

        wait.until(ExpectedConditions.elementToBeClickable(NEXT)).click();
    }


    public void submitRequest() {
        driver.findElement(SUBMIT).click();
    }

    public boolean isDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(WIZARD)
        ).isDisplayed();
    }

    public void goBack() {
        driver.findElement(BACK).click();
    }
}
