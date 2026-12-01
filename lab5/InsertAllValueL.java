import java.util.ArrayList;
import java.util.List;

public class InsertAllValueL {

    public static void changeList(List<Integer> list, int e) {
        int index = list.indexOf(e);
        if (index == -1) {
            return;
        }

        List<Integer> copy = new ArrayList<>(list);
        for (int i = 0; i < copy.size(); i++) {
            list.add(index + 1 + i, copy.get(i));
        }
    }
}