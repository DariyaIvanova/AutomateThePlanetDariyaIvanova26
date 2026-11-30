
package tests;

import base.BaseTest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import components.Header;
import models.NewRequestData;
import models.RequestRow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.LoginPage;
import pages.MyRequestPage;
import pages.NewRequestPage;
import models.Priority;
import org.junit.jupiter.params.provider.EnumSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Stream;

public class RequestDataDrivenTest extends BaseTest {

//Чете данните от requests.json чрез Jackson и @MethodSource, създава заявки и проверява приоритетите им.
    @ParameterizedTest(name = "[{index}] {0}")
    @MethodSource("requestsFromJson")
    public void requestFromJson_isSubmittedWithCorrectPriority(NewRequestData data) {

       /*
       requests.json
Jackson преобразува JSON записите в NewRequestData.
@MethodSource
JUnit изпълнява теста поотделно за всеки запис.
Selenium + Assertions
Създава заявката и сравнява записания приоритет с очаквания.
При сегашния JSON очакваме три изпълнения: HIGH, URGENT и MEDIUM.
        */


        // Arrange
        LoginPage loginPage = new LoginPage(driver, wait);
        Header header = new Header(driver, wait);
        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);
        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        loginPage.open();
        loginPage.citizenPrefillLogin();

        wait.until(ExpectedConditions.urlContains("/dashboard"));

        String requestTitle = data.title() + " " + System.currentTimeMillis();

        // Act - Create request using JSON test data
        header.openNewRequests();

        newRequestPage.fillBasicInformation(
                requestTitle,
                "This service request is created automatically using JSON test data for validation.",
                data.category(),
                data.priority().name()
        );

        newRequestPage.fillLocationDetails(
                "197 Street",
                "Varna",
                "9000",
                "Near the main park entrance"
        );

        newRequestPage.fillContactInformation(
                "justexample@gmail.com",
                "0888123456"
        );

        newRequestPage.fillAdditionalDetails();
        newRequestPage.submitRequest();

        // Open My Requests
        wait.until(ExpectedConditions.urlMatches(
                ".*/citizen/requests/?(?:\\?.*)?$"
        ));

        List<RequestRow> requests = myRequestPage.getRequestRows();

        // Assert - Verify the saved priority
        List<RequestRow> createdRequests = wait.until(webDriver -> {

            List<RequestRow> matchingRequests = myRequestPage.getRequestRows()
                    .stream()
                    .filter(request -> request.title().equals(requestTitle))
                    .toList();

            return matchingRequests.isEmpty() ? null : matchingRequests;
        });

        Assertions.assertEquals(
                1,
                createdRequests.size(),
                "Created request not found: " + requestTitle
        );

        Assertions.assertEquals(
                data.priority().name(),
                createdRequests.get(0).priority().toUpperCase(),
                "Incorrect priority for request: " + requestTitle
        );
    }

//Използва @EnumSource, за да провери автоматично всички стойности на Priority
    @ParameterizedTest(name = "[{index}] Priority {0} is saved correctly")
    @EnumSource(Priority.class) //Как работи @EnumSource - казва на JUnit да изпълни теста по веднъж за всяка стойност от Priority
    public void everyPriority_isSavedCorrectly(Priority priority) {

        // Arrange
        LoginPage loginPage = new LoginPage(driver, wait);
        Header header = new Header(driver, wait);
        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);
        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        NewRequestData data = NewRequestData.builder()
                .priority(priority)
                .build();
        //Задаваме само приоритета. Заглавието и категорията идват от валидните стойности по подразбиране в Builder.

        String requestTitle = data.title();

        loginPage.open();
        loginPage.citizenPrefillLogin();

        wait.until(ExpectedConditions.urlContains("/dashboard"));

        // Act - Create request with the selected priority
        header.openNewRequests();

        newRequestPage.fillBasicInformation(
                requestTitle,
                "This service request is created automatically to verify that the selected priority is saved correctly.",
                data.category(),
                data.priority().name()
        );

        newRequestPage.fillLocationDetails(
                "197 Street",
                "Varna",
                "9000",
                "Near the main park entrance"
        );

        newRequestPage.fillContactInformation(
                "justexample@gmail.com",
                "0888123456"
        );

        newRequestPage.fillAdditionalDetails();
        newRequestPage.submitRequest();

        wait.until(ExpectedConditions.urlMatches(
                ".*/citizen/requests/?(?:\\?.*)?$"
        ));

        // Assert - Verify the saved priority
        List<RequestRow> createdRequests = wait.until(webDriver -> {

            List<RequestRow> matchingRequests = myRequestPage.getRequestRows()
                    .stream()
                    .filter(request -> request.title().equals(requestTitle))
                    .toList();

            return matchingRequests.isEmpty() ? null : matchingRequests;
        });
        Assertions.assertEquals(
                1,
                createdRequests.size(),
                "Created request not found: " + requestTitle
        );

        Assertions.assertEquals(
                priority.name(),
                createdRequests.get(0).priority().toUpperCase(),
                "Incorrect saved priority for request: " + requestTitle
        );
    }


    private static Stream<NewRequestData> requestsFromJson() throws IOException {

        try (InputStream json = RequestDataDrivenTest.class
                .getResourceAsStream("/requests.json")) {

            if (json == null) {
                throw new IOException("requests.json not found");
            }

            List<NewRequestData> requests = new ObjectMapper()
                    .readValue(json, new TypeReference<List<NewRequestData>>() {});

            return requests.stream();
        }
    }


}
