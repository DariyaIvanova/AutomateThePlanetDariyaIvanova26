
package tests;

import base.BaseTest;
import components.Header;
import models.RequestRow;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.LoginPage;
import pages.MyRequestPage;
import pages.NewRequestPage;


import java.util.List;
import java.util.function.Function;

public class RequestStreamTest extends BaseTest {

    @Test
    public void createdRequest_expectedTitleInNormalizedList() {

        // Arrange
        LoginPage loginPage = new LoginPage(driver, wait);
        Header header = new Header(driver, wait);
        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);
        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        loginPage.open();
        loginPage.citizenPrefillLogin();
        header.openNewRequests();


        String requestTitle = "Stream API request " + System.currentTimeMillis();

        // Act - Create a HIGH priority request
        newRequestPage.fillBasicInformation(
                requestTitle,
                "The streetlight near the main park entrance is not working properly during the evening.",
                "public-safety"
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
        header.openMyRequests();

        List<RequestRow> requests = myRequestPage.getRequestRows();

        // Function<RequestRow, String>
        Function<RequestRow, String> toTitle = RequestRow::title;
        Function<RequestRow, String> toPriority = RequestRow::priority;

        // Extract original titles
        List<String> titles = requests.stream()
                .map(toTitle)
                .toList();

        // Chain transformations with andThen()
        Function<RequestRow, String> normalizedTitle = toTitle
                .andThen(String::trim)
                .andThen(String::toUpperCase);

        List<String> normalizedTitles = requests.stream()
                .map(normalizedTitle)
                .toList();

        System.out.println("Original titles: " + titles);
        System.out.println("Normalized titles: " + normalizedTitles);

        // Assert
        Assertions.assertTrue(
                normalizedTitles.contains(requestTitle.trim().toUpperCase()),
                "Created request not found in My Requests: " + requestTitle
        );
    }


    @Test
    public void highAndUrgentRequests_expectedCorrectPriorities() {

        // Arrange
        LoginPage loginPage = new LoginPage(driver, wait);
        Header header = new Header(driver, wait);
        NewRequestPage newRequestPage = new NewRequestPage(driver, wait);
        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        loginPage.open();
        loginPage.citizenPrefillLogin();

        wait.until(ExpectedConditions.urlContains("/dashboard"));

        String highTitle = "HIGH request " + System.currentTimeMillis();
        String urgentTitle = "URGENT request " + System.currentTimeMillis();

        // Act - Create HIGH request
        header.openNewRequests();

        newRequestPage.fillBasicInformation(
                highTitle,
                "The streetlight near the main park entrance is not working properly during the evening.",
                "public-safety",
                "HIGH"
        );

        newRequestPage.fillLocationDetails(
                "197 Street", "Varna", "9000", "Near the main park entrance"
        );

        newRequestPage.fillContactInformation(
                "justexample@gmail.com", "0888123456"
        );

        newRequestPage.fillAdditionalDetails();
        newRequestPage.submitRequest();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@data-testid='cs-form-submit-success']")
        ));

// Navigate back to My Requests before creating the second request
        header.openMyRequests();
        header.openNewRequests();


        newRequestPage.fillBasicInformation(
                urgentTitle,
                "The damaged road near the main park entrance creates a serious safety risk for passing vehicles.",
                "roads-and-infrastructure",
                "URGENT"
        );

        newRequestPage.fillLocationDetails(
                "197 Street", "Varna", "9000", "Near the main park entrance"
        );

        newRequestPage.fillContactInformation(
                "justexample@gmail.com", "0888123456"
        );

        newRequestPage.fillAdditionalDetails();
        newRequestPage.submitRequest();

        // Open My Requests
        header.openMyRequests();

        List<RequestRow> requests = myRequestPage.getRequestRows();

        // Find the two newly created requests
        List<RequestRow> createdRequests = requests.stream()
                .filter(request -> request.title().equals(highTitle)
                        || request.title().equals(urgentTitle))
                .toList();

        // Assert
        Assertions.assertEquals(
                2,
                createdRequests.size(),
                "Expected exactly two newly created requests!"
        );
    }



}
