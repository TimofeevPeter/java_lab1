import java.lang.reflect.Field;

public class DefaultProcessor {
    public static  void process(Object obj) {
        Class<?> klass = obj.getClass();

        Default classDefault = klass.getAnnotation(Default.class);
        if (classDefault != null) {
            System.out.println("Класс " + klass.getSimpleName()
            + " имеет начальный тип " + classDefault.value().getSimpleName());
        }

        Field[] fields = klass.getDeclaredFields();
        for (Field field : fields) {
            Default fieldDefault = field.getAnnotation(Default.class);
            if (fieldDefault != null) {
                System.out.println("Поле " + field.getName() +
                " имеет начальный тип " + fieldDefault.value().getSimpleName());
            }
        }

    }
}
