
package extensions;

import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestLogger implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context) throws Exception {

        // Проверяваме дали тестът е завършил с грешка
        String result = context.getExecutionException().isPresent()
                ? "FAILED"
                : "PASSED";

        // Подготвяме времето, името и резултата
        String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        String logLine = time + " | " +
                context.getDisplayName() + " | " +
                result + System.lineSeparator();

        // Създаваме директорията, ако не съществува
        Path logDir = Path.of("target", "logs");
        Files.createDirectories(logDir);

        // Добавяме нов ред, без да изтриваме предишните
        Files.writeString(
                logDir.resolve("test-run.log"),
                logLine,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }
}

//Как работи?
//- AfterTestExecutionCallback се изпълнява автоматично след тестовия метод.
//- getExecutionException() проверява дали тестът е завършил с грешка.
//- LocalDateTime.now() взема текущото време.
//- Files.createDirectories() създава target/logs, ако липсва.
//- StandardOpenOption.APPEND добавя ред в края на файла, без да изтрива съществуващото съдържание.
//- StandardOpenOption.CREATE създава файла при първото изпълнение.
//Този callback отчита резултата от тестовия метод. За грешки в @BeforeEach или @AfterEach ще е
// необходим друг JUnit callback, но за предвидените проверки на тестовете използваме този.