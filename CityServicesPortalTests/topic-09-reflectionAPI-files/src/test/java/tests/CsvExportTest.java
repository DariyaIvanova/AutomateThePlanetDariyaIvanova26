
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
import pages.Pages;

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

        driver.get(BASE_URL);
        loginPage.citizenPrefillLogin();


        wait.until(ExpectedConditions.urlContains("/dashboard"));
        // Отваряме страницата и създаваме Page Object чрез Reflection
        //Вместо ръчно да създаваме MyRequestPage и да отваряме адреса с driver.get(), вече използваме:
        MyRequestPage myRequestPage = Pages.open(driver, MyRequestPage.class);


        //Така запазваме данните от таблицата, преди да изтеглим CSV файла
       List<RequestCsvRow> gridRows = myRequestPage.getRequestCsvRows();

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


        // Прочитаме всички редове от CSV файла
        List<String> lines = Files.readAllLines(csvFile);

        // Пропускаме заглавния ред и взимаме Request ID и Title
        List<RequestCsvRow> csvRows = lines.stream()
                .skip(1)
                .map(line -> {
                    String[] columns = line.split(",", -1);
                    return new RequestCsvRow(columns[0], columns[1]);
                })
                .toList();


        // Сравняваме редовете от файла с тези от таблицата
        Assertions.assertEquals(
               gridRows,
                csvRows,
                "CSV data does not match My Requests table"
        );
        //Как работи?
        //- Files.readAllLines(csvFile) прочита файла.
        //- .skip(1) пропуска заглавния ред.
        //- split(",", -1) разделя колоните.-1 означава да се запазят и празните полета в края на реда.
        //- columns[0] е Request ID, а columns[1] е Title.
        //- Assertions.assertEquals() сравнява двата списъка от RequestCsvRow.


        System.out.println("Downloaded CSV: " + csvFile.getFileName());
    }
}
