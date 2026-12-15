
package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class LocatorLinterTest {
//Какво прави кодът?
//- Path.of() посочва папките за проверка.
//- Files.walk() намира файловете в папката и нейните подпапки.
//- .filter() оставя само файловете с разширение .java.
//- Files.readAllLines() прочита съдържанието на всеки файл.
//- System.out.println() показва кои файлове са прочетени.

    @Test
    public void checkLocatorsTest() throws IOException {

        // Папките, които ще проверяваме
        List<Path> folders = List.of(
                Path.of("src/main/java/pages"),
                Path.of("src/main/java/components")
        );

        for (Path folder : folders) {

            // Намираме всички Java файлове
            try (Stream<Path> files = Files.walk(folder)) {

                List<Path> javaFiles = files
                        .filter(path -> path.toString().endsWith(".java"))
                        .toList();

                // Прочитаме всеки файл

                for (Path file : javaFiles) {

                    List<String> lines = Files.readAllLines(file);

                    // Проверяваме всеки ред от файла
                    for (int i = 0; i < lines.size(); i++) {

                        String line = lines.get(i);
                        // Пропускаме коментарите
                        if (line.trim().startsWith("//")) {
                            continue;
                        }
                        if (i > 0 && lines.get(i - 1).trim().startsWith("// locator-ok: ")
                                && !lines.get(i - 1).trim().substring("// locator-ok: ".length()).isBlank()) {
                            continue;
                        }
                        //проверява дали предходният ред съдържа // locator-ok: с посочена причина.
                        // Ако има такава, пропуска проверките за текущия ред.

                        // Проверяваме за абсолютен XPath
                        Assertions.assertFalse(
                                line.contains("By.xpath(\"/html"),
                                "Absolute XPath found in "
                                        + file.getFileName()
                                        + " at line " + (i + 1)
                        );


                        // Проверяваме за генерирани ID като :r1: и :r15:
                        //Изразът .*:r\\d+:.* проверява дали редът съдържа ID от този формат.
                        //Например:
                        //- :r1: - ще бъде открит.
                        //- :r15: - ще бъде открит.
                        //- cs-new-request-title - няма да бъде отчетен като нарушение.
                        Assertions.assertFalse(
                                line.matches(".*:r\\d+:.*"),
                                "Generated ID found in "
                                        + file.getFileName()
                                        + " at line " + (i + 1)
                        );


                        // Проверяваме за генерирани CSS класове
                        //Регулярният израз \\.css-[a-zA-Z0-9]+ открива CSS класове, които започват с .css- и продължават с букви или цифри.
                        //Например:
                        //- .css-1abc23 - ще бъде открит.
                        //- .css-xyz - ще бъде открит.
                        //- [data-testid='cs-new-request-title'] - няма да бъде отчетен като нарушение.
                        Assertions.assertFalse(
                                line.matches(".*\\.css-[a-zA-Z0-9]+.*"),
                                "Generated CSS class found in "
                                        + file.getFileName()
                                        + " at line " + (i + 1)
                        );

                        // Проверяваме за позиционни индекси като [1], [2], [3]
                        Assertions.assertFalse(
                                line.matches(".*\\[\\d+\\].*"),
                                "Positional index found in "
                                        + file.getFileName()
                                        + " at line " + (i + 1)
                        );

                    }
                }

            }
        }
    }
}
