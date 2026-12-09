
package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import pages.LoginPage;

public class LoginNegativeTest extends BaseTest {

    //@CsvFileSource зарежда тестовите данни от login-negative.csv.
    // Параметрите на метода получават стойностите от всяка колона
    //numLinesToSkip = 1 пропуска заглавния ред
    //useHeadersInDisplayName = true позволява на JUnit да използва имената на
    //колоните при визуализирането на тестовите изпълнения.
    @ParameterizedTest(name = "[{index}] {0}")
    @CsvFileSource(
            resources = "/login-negative.csv",
            useHeadersInDisplayName = true
    )
    public void loginWithWrongPassword_shouldShowError(
            String scenario,
            String password) {

        // Arrange
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.open();

        // Act - Attempt login with an incorrect password
        loginPage.loginWithWrongCitizenPassword(password);

        System.out.println("Scenario: " + scenario);
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page content: " + driver.findElement(
                org.openqa.selenium.By.tagName("body")
        ).getText());

        // Assert - Login must be rejected
        String errorMessage = loginPage.getErrorMessage();

        Assertions.assertFalse(
                errorMessage.isBlank(),
                "Expected a login error for scenario: " + scenario
                //Потвърждава, че приложението е показало непразно съобщение за грешка.
        );

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "User should remain on the login page: " + scenario
                //Проверява, че след неуспешния опит потребителят остава на страницата за вход
        );
    }
}
