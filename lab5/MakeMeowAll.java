import java.util.List;

public class MakeMeowAll {

    public static void makeMeow(List<Meow_int> animals) {
        for (Meow_int animal : animals) {
            animal.meow();
        }
    }
}
