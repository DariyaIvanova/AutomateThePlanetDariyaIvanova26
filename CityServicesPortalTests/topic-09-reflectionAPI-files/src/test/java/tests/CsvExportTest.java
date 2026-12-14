
package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.LoginPage;
import pages.MyRequestPage;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import models.RequestCsvRow;
import java.util.List;

public class CsvExportTest extends BaseTest {

    @Test
    public void exportMyRequestsToCsv() throws Exception {

        // Папка за изтеглените файлове
        Path downloadDir = Path.of("target", "downloads").toAbsolutePath();

        // Изтриваме старите файлове
        try (Stream<Path> files = Files.list(downloadDir)) {
            for (Path file : files.toList()) {
                Files.delete(file);
            }
        }

        // Влизаме като Citizen
        LoginPage loginPage = new LoginPage(driver, wait);
        MyRequestPage myRequestPage = new MyRequestPage(driver, wait);

        driver.get(BASE_URL);
        loginPage.citizenPrefillLogin();

        wait.until(ExpectedConditions.urlContains("/dashboard"));

        // Отваряме My Requests
        driver.get("http://localhost:5173/citizen/requests");

        // Експортираме CSV
        myRequestPage.exportToCsv();

        // Изчакваме файлът да бъде изтеглен
        Path csvFile = wait.until(d -> {
            try (Stream<Path> files = Files.list(downloadDir)) {
                return files
                        .filter(path -> path.toString().endsWith(".csv"))
                        .findFirst()
                        .orElse(null);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        Assertions.assertTrue(
                Files.size(csvFile) > 0,
                "CSV file is empty"
        );

        System.out.println("Downloaded CSV: " + csvFile.getFileName());
    }
}
