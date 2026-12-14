
package base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.nio.file.Files;
import java.nio.file.Path;

import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;
import extensions.TestLogger;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(TestLogger.class)
public abstract class BaseTest {

    protected static String BASE_URL;

    protected WebDriver driver;
    protected WebDriverWait wait;



    //Properties прочита настройките от файла.
    //System.getProperty() проверява дали сме подали стойност чрез -D. Ако няма такава, използва стойността от файла.
    //Boolean.parseBoolean() преобразува true или false.
    //Integer.parseInt() преобразува timeout в число.
    //try (...) автоматично затваря файла след прочитането му.

    @BeforeEach
    void setUp() throws Exception {


        // Зареждаме настройките от файла
        Properties config = new Properties();

        try (InputStream file = getClass().getResourceAsStream("/config.properties")) {
            if (file == null) {
                throw new IllegalStateException("config.properties not found");
            }
            config.load(file);
        }

        // -D има предимство пред стойностите във файла
        BASE_URL = System.getProperty("baseUrl", config.getProperty("baseUrl"));
        boolean headless = Boolean.parseBoolean(
                System.getProperty("headless", config.getProperty("headless"))
        );
        int timeout = Integer.parseInt(
                System.getProperty("timeout", config.getProperty("timeout"))
        );

        // Настройваме браузъра

        // Настройваме браузъра
        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments("--headless");
        }

        options.addArguments("--window-size=1920,1080");

        // Създаваме папка за изтеглените CSV файлове
        //Path.of() определя директорията за изтегляне.
        //Files.createDirectories() я създава, ако не съществува.
        //download.default_directory указва на Chrome къде да записва файловете.
        //download.prompt_for_download=false изключва диалога за потвърждение.

        Path downloadDir = Path.of("target", "downloads").toAbsolutePath();
        Files.createDirectories(downloadDir);

        // Chrome ще записва файловете в тази папка
        options.setExperimentalOption("prefs", java.util.Map.of(
                "download.default_directory", downloadDir.toString(),
                "download.prompt_for_download", false
        ));

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
