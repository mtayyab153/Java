import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class QueueDemo {
    public static void show(){
        Queue<String> queue = new ArrayDeque<>();

        queue.add("b");
        queue.add("a");
        queue.add("c");
        // c->  a->   b->

        var front = queue.peek();
        System.out.println(front);
        System.out.println(queue);

        var remove = queue.remove();
        System.out.println(remove);
        System.out.println(queue);


    }
}
