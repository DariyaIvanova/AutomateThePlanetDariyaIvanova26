
package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface PageUrl {
    String value();
}
//Какво означава кодът?
//- @Retention(RetentionPolicy.RUNTIME) позволява анотацията да бъде прочетена чрез Reflection по време на изпълнение.
//- @Target(ElementType.TYPE) означава, че анотацията може да се използва върху класове.
//- String value() съхранява адреса на страницата.
//След това отвори MyRequestPage.java и постави анотацията непосредствено над класа: