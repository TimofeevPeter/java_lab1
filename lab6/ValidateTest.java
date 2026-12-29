import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidateProcessorTest {

    @Validate({String.class, Integer.class, Double.class})
    static class ValidatedUser {
        private String name = "Люций";
    }

    // Тестовый класс с пустым массивом
    @Validate({})
    static class EmptyValidatedUser {
        private String value = "тест";
    }

    @Test
    void testValidateExtractsClasses() {
        ValidatedUser user = new ValidatedUser();
        ValidateProcessor.process(user);

        // Если обработчик выводит в консоль, можно проверить через перехват вывода
        assertDoesNotThrow(() -> ValidateProcessor.process(user));
    }

    @Test
    void testValidateThrowsOnEmptyArray() {
        EmptyValidatedUser user = new EmptyValidatedUser();

        // Проверяем, что при пустом массиве выбрасывается IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            ValidateProcessor.process(user);
        });
    }
}