public class Main {
    public static void main(String[] args) {
        InvokeClass obj = new InvokeClass();
        InvokeProcessor.process(obj);

        Human human = new Human();
        DefaultProcessor.process(human);

        String resultString = ToStringProcessor.buildToString(human);
        System.out.println(resultString);

        ValidateHuman human1 = new ValidateHuman();
        ValidateProcessor.process(human1);

        TwoConfig config = new TwoConfig();
        TwoProcessor.process(config);

        CacheService service = new CacheService();
        CacheProcessor.process(service);
    }
}