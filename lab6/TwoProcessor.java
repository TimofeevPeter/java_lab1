public class TwoProcessor {
    public static void process(Object obj) {
        Class<?> clazz = obj.getClass();
        Two annotation = clazz.getAnnotation(Two.class);

        if (annotation != null) {
            System.out.println("first: " + annotation.first());
            System.out.println("second: " + annotation.second());
        } else {
            System.out.println("Аннотация @Two не обнаружена");
        }
    }
}