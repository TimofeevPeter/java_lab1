public class InvokeClass {
    @Invoke
    public void hello() {
        System.out.println("Привет");
    }

    @Invoke
    public void counter() {
        int count = 0;
        count++;
        System.out.println(count);

    }

    public void notInvoke() {
        System.out.println("Вызов не через Invoke, то есть не вызывается автоматически.");
    }

}
