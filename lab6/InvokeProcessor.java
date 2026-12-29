import java.lang.reflect.Method;

public class InvokeProcessor {
    public static void process(Object obj) {
        Class<?> klass = obj.getClass();
        Method[] methods = klass.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Invoke.class)) {
                try {
                    method.setAccessible(true); //снимаем проверку для private
                    method.invoke(obj);  //вызов метода без параметров
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

}
