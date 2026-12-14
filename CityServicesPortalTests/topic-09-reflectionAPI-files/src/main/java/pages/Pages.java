
package pages;

import annotations.PageUrl;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.time.Duration;
import java.util.Properties;

public class Pages {

    public static <T> T open(WebDriver driver, Class<T> pageClass) throws Exception {

        // Прочитаме анотацията от класа
        PageUrl annotation = pageClass.getAnnotation(PageUrl.class);

        if (annotation == null) {
            throw new IllegalArgumentException("Missing @PageUrl annotation");
        }

        // Зареждаме настройките
        Properties config = new Properties();

        try (InputStream file = Pages.class.getResourceAsStream("/config.properties")) {
            if (file == null) {
                throw new IllegalStateException("config.properties not found");
            }
            config.load(file);
        }

        String baseUrl = System.getProperty("baseUrl", config.getProperty("baseUrl"));
        int timeout = Integer.parseInt(
                System.getProperty("timeout", config.getProperty("timeout"))
        );

        // Отваряме адреса от анотацията
        String url = URI.create(baseUrl).resolve(annotation.value()).toString();
        driver.get(url);

        // Създаваме Page Object чрез Reflection
        Constructor<T> constructor = pageClass.getConstructor(
                WebDriver.class, WebDriverWait.class
        );

        return constructor.newInstance(
                driver,
                new WebDriverWait(driver, Duration.ofSeconds(timeout))
        );
    }
}

//Reflection е в тези два реда:
//pageClass.getAnnotation(PageUrl.class);
//pageClass.getConstructor(WebDriver.class, WebDriverWait.class);
//
//
//Първият прочита анотацията. Вторият намира конструктора на страницата, а newInstance() създава обекта.