import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ListQueue {
    public static Queue<Integer> build(List<Integer> list) {
        Queue<Integer> queue = new LinkedList<>();

        for (int element : list) {
            queue.add(element);
        }

        for (int i = list.size() - 1; i >= 0; i--) {
            queue.add(list.get(i));
        }

        return queue;
    }
}
