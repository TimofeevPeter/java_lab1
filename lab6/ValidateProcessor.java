public class ValidateProcessor {
    public static void process(Object obj) {
        Class<?> klass = obj.getClass();
        Validate annotation = klass.getAnnotation(Validate.class);

        if (annotation != null) {
            Class<?>[] classes = annotation.value();
            System.out.println("Классы для проверки:");
            for (Class<?> cls : classes) {
                System.out.println("  - " + cls.getSimpleName());
            }
        } else {
            System.out.println("Аннотация @Validate не обнаружена");
        }
    }
}
