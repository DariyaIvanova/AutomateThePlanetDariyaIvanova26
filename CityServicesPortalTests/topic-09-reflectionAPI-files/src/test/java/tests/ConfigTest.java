
package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConfigTest extends BaseTest {

    @Test
    public void configIsLoaded() {

        driver.get(BASE_URL);

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "Login page was not opened"
        );
    }

}
