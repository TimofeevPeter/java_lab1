public class ValidateProcessor {
    public static void process(Object obj) {
        Class<?> clazz = obj.getClass();
        Validate annotation = clazz.getAnnotation(Validate.class);

        if (annotation != null) {
            Class<?>[] classes = annotation.value();

            if (classes.length == 0) {
                throw new IllegalArgumentException("Список классов для проверки пуст");
            }

            System.out.println("Классы для проверки:");
            for (Class<?> cls : classes) {
                System.out.println("  - " + cls.getSimpleName());
            }
        } else {
            System.out.println("Аннотация @Validate не найдена");
        }
    }
}