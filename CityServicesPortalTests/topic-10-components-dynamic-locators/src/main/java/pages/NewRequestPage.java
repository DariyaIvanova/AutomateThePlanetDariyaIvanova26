
package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import components.TextField;
import components.MuiSelect;
import components.RadioGroup;
import components.ButtonField;
import components.CheckboxField;

public class NewRequestPage {

    //казва какъв тип е полето. - декларация
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final TextField title;
    private final TextField description;
    private final MuiSelect category;
    private final RadioGroup priority;
    private final ButtonField nextButton;
    private final TextField street;
    private final TextField city;
    private final TextField postalCode;
    private final TextField location;
    private final TextField email;
    private final TextField phone;
    private final CheckboxField agreeTerms;
    private final ButtonField submitButton;

    public NewRequestPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;

        //Инициализация:създава обекта и го присвоява на полето.
        this.title = new TextField(driver, "new-request", "title");
        this.description = new TextField(driver, "new-request", "description");
        this.category = new MuiSelect(wait, "cs-new-request-category");
        this.priority = new RadioGroup(driver, "priority");
        this.nextButton = new ButtonField(driver, "new-request", "wizard-next");
        this.street = new TextField(driver, "new-request", "street-address");
        this.city = new TextField(driver, "new-request", "city");
        this.postalCode = new TextField(driver, "new-request", "postal-code");
        this.location = new TextField(driver, "new-request", "location-text");
        this.email = new TextField(driver, "new-request", "email");
        this.phone = new TextField(driver, "new-request", "phone");
        this.agreeTerms = new CheckboxField(driver, "new-request", "agree-terms");
        this.submitButton = new ButtonField(driver, "new-request", "wizard-submit");
    }

    private final By WIZARD = By.xpath("//*[@data-testid='cs-new-request-wizard']");
    private final By BACK = By.xpath("//button[@data-testid='cs-new-request-wizard-back']");

    public void fillBasicInformation(String requestTitle,
                                     String requestDescription,
                                     String requestCategory,
                                     String requestPriority) {

        // Попълваме заглавието
        title.type(requestTitle);

        Assertions.assertEquals(
                requestTitle,
                title.value(),
                "Title field contains an incorrect value"
        );

        // Попълваме описанието
        description.type(requestDescription);

        Assertions.assertEquals(
                requestDescription,
                description.value(),
                "Description field contains an incorrect value"
        );

        // Избираме категорията и приоритета
        category.select(requestCategory);
        priority.choose(requestPriority);

        // Преминаваме към следващата стъпка
        nextButton.click();
    }

    public void fillLocationDetails(String streetAddress, String cityName,
                                    String postal, String locationText) {

        // Попълваме адреса
        street.type(streetAddress);
        Assertions.assertEquals(streetAddress, street.value());

        // Попълваме града
        city.type(cityName);
        Assertions.assertEquals(cityName, city.value());

        // Попълваме пощенския код
        postalCode.type(postal);
        Assertions.assertEquals(postal, postalCode.value());

        // Попълваме местоположението
        location.type(locationText);
        Assertions.assertEquals(locationText, location.value());

        // Преминаваме към следващата стъпка
        nextButton.click();
    }


    public void fillContactInformation(String contactEmail, String contactPhone) {

        // Попълваме имейла
        email.type(contactEmail);

        Assertions.assertEquals(
                contactEmail,
                email.value(),
                "Email field contains an incorrect value"
        );

        // Попълваме телефона
        phone.type(contactPhone);

        Assertions.assertEquals(
                contactPhone,
                phone.value(),
                "Phone field contains an incorrect value"
        );

        // Преминаваме към следващата стъпка
        nextButton.click();
    }


    public void fillAdditionalDetails() {

        // Маркираме съгласието с условията
        agreeTerms.check();

        // Преминаваме към следващата стъпка
        nextButton.click();
    }

    public void submitRequest() {

        // Изпращаме заявката
        submitButton.click();
    }


    public boolean isDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(WIZARD)
        ).isDisplayed();
    }

    public boolean isRequestSubmittedSuccessfully() {

        // Проверяваме съобщението за успешно изпращане
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-testid='cs-form-submit-success']")
                )
        ).isDisplayed();
    }

    // Проверяваме дали wizard-ът е останал на първата стъпка
    public boolean isOnFirstStep() {
        return driver.findElement(WIZARD)
                .getText()
                .contains("Step 1 of 5: Basic Information");
    }

    public void goBack() {
        driver.findElement(BACK).click();
    }

    // Въвеждаме заглавие
    public void enterTitle(String text) {
        title.type(text);
    }

    // Връщаме съобщението за грешка
    public String getTitleError() {
        return title.errorText();
    }

    // Връщаме брояча на символите
    public String getTitleCharCount() {
        return title.charCount();
    }

    // Натискаме Next
    public void clickNext() {
        nextButton.click();
    }

}