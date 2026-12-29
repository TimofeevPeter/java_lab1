import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)  // только на класс
@Retention(RetentionPolicy.RUNTIME)
public @interface Two {
    String first();
    int second();
}