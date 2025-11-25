import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
    Synchronize collections achieve thread-safety through locks.
    In case of increase in no of thread it can have negative impact on performance
    so we can use concurrent collections.
 */
//Remember regular hashmap is not thread-safe so we have to use ConcurrentHashMap();
public class ThreadDemo {
    public static void show(){
        Map<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "a");
        map.get(1);
        map.remove(1);
    }
}
