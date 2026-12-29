public class CacheProcessor {
    public static void process(Object obj) {
        Class<?> clazz = obj.getClass();
        Cache annotation = clazz.getAnnotation(Cache.class);

        if (annotation != null) {
            String[] areas = annotation.value();
            if (areas.length == 0) {
                System.out.println("Список кэшируемых областей пуст");
            } else {
                System.out.println("Кэшируемые области:");
                for (String area : areas) {
                    System.out.println("  - " + area);
                }
            }
        } else {
            System.out.println("Аннотация @Cache не найдена");
        }
    }
}