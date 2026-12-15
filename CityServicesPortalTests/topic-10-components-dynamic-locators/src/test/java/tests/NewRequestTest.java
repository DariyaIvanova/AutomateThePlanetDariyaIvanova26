
package tests;

import base.BaseTest;
import components.Header;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MyRequestPage;
import pages.NewRequestPage;

public class NewRequestTest extends BaseTest {

    @Test
    public void createNewRequestTest() {

        // Влизаме като Citizen
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open();
        loginPage.citizenPrefillLogin();

        // Отваряме страницата New Request
        Header header = new Header(driver, wait);
        header.openNewRequests();

        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);

        Assertions.assertTrue(
                newRequestPage.isDisplayed(),
                "New Request wizard is not displayed"
        );

        // Попълваме първата стъпка чрез компонентите
        newRequestPage.fillBasicInformation(
                "Broken streetlight",
                "The streetlight near the park is not working properly during night.",
                "public-safety",
                "HIGH"
        );

        // Стъпка 2: Адрес
        newRequestPage.fillLocationDetails(
                "197 Street",
                "Varna",
                "9000",
                "Near the main park entrance"
        );

        // Стъпка 3: Контактна информация
        newRequestPage.fillContactInformation(
                "justexample@gmail.com",
                "0888123456"
        );

        // Стъпка 4: Допълнителни данни
        newRequestPage.fillAdditionalDetails();

        // Изпращаме заявката
        newRequestPage.submitRequest();

        // Проверяваме дали заявката е създадена успешно
        Assertions.assertTrue(
                newRequestPage.isRequestSubmittedSuccessfully(),
                "Request was not submitted successfully"
        );
    }


    @Test
    public void invalidTitleTest() {

        // Влизаме като Citizen
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open();
        loginPage.citizenPrefillLogin();

        // Отваряме New Request
        Header header = new Header(driver, wait);
        header.openNewRequests();

        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);

        // Въвеждаме невалидно заглавие от 4 символа
        newRequestPage.enterTitle("Test");

        // Проверяваме брояча
        Assertions.assertEquals(
                "4/120 characters",
                newRequestPage.getTitleCharCount(),
                "Title character counter is incorrect"
        );

        // Опитваме да преминем към следващата стъпка
        newRequestPage.clickNext();

        // Проверяваме съобщението за грешка
        Assertions.assertEquals(
                "Title must be at least 5 characters",
                newRequestPage.getTitleError(),
                "Title validation message is incorrect"
        );

        // Проверяваме, че Next не преминава към стъпка 2
        Assertions.assertTrue(
                newRequestPage.isOnFirstStep(),
                "Wizard moved to the next step despite invalid title"
        );
    }


    @Test
    public void findRequestByCodeTest() {

        // Влизаме като Citizen
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open();
        loginPage.citizenPrefillLogin();

        // Отваряме My Requests
        Header header = new Header(driver, wait);
        header.openMyRequests();

        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        // Тук ще поставим реален Request ID от таблицата
        String requestCode = "REQ-2026-287418";

        // Проверяваме дали намираме точния ред
        Assertions.assertTrue(
                myRequestPage.row(requestCode).isDisplayed(),
                "Request row was not found: " + requestCode
        );

        // Отваряме подробностите за намерената заявка
        myRequestPage.openDetailsByCode(requestCode);


       // Проверяваме дали сме напуснали страницата My Requests
        Assertions.assertNotEquals(
                "http://localhost:5173/citizen/requests",
                driver.getCurrentUrl(),
                "Request details page was not opened"
        );

        // Проверяваме, че е отворена точно търсената заявка
        Assertions.assertEquals(
                requestCode,
                myRequestPage.getOpenedRequestCode(),
                "Opened request has an incorrect Request ID"
        );
    }


}
