import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ToStringTest {
    static class TestUser {
        @ToString(Mode.YES)
        private String name = "Люций";

        @ToString(Mode.YES)
        private int age = 19;

        @ToString(Mode.NO)
        private String password = "qwerty12345";

        private String email = "qwerty123@mail.ru";  // без аннотации
    }

    @Test
    void testToStringIncludesOnlyYesFields() {
        TestUser user = new TestUser();
        String result = ToStringProcessor.buildToString(user);

        // Проверяем, что поля с Mode.YES присутствуют
        assertTrue(result.contains("name=Люций"), "Поле name должно быть в строке");
        assertTrue(result.contains("age=19"), "Поле age должно быть в строке");

        // Проверяем, что поле с Mode.NO отсутствует
        assertFalse(result.contains("qwerty12345"), "Поле password не должно быть в строке");

        // Проверяем, что поле без аннотации отсутствует
        assertFalse(result.contains("qwerty123@mail.ru"), "Поле email без аннотации не должно быть в строке");
    }

    @Test
    void testToStringFormat() {
        TestUser user = new TestUser();
        String result = ToStringProcessor.buildToString(user);

        // Проверяем формат: "TestUser[name=Петя, age=19]"
        assertTrue(result.startsWith("TestUser["), "Строка должна начинаться с имени класса");
        assertTrue(result.endsWith("]"), "Строка должна заканчиваться ]");
    }
}