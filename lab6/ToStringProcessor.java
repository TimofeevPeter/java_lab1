import java.lang.reflect.Field;

public class ToStringProcessor {
    public static String buildToString(Object obj) {
        Class<?> klass = obj.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(klass.getSimpleName()).append("[");

        Field[] fields = klass.getDeclaredFields();
        boolean first = true;

        for (Field field : fields) {
            ToString annotation = field.getAnnotation(ToString.class);
            if (annotation != null && annotation.value() == Mode.YES) {
                try {
                    field.setAccessible(true);
                    Object value = field.get(obj);
                    if (!first) {
                        sb.append(", ");
                    }
                    sb.append(field.getName()).append("=").append(value);
                    first = false;
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
