/*
    HashMaps are based on Hash Tables . It provides faster searching with O(1)
 */
import java.util.HashMap;
import java.util.Map;

public class MapDemo {

    public static void show() {
        Map<String, Integer> map = new HashMap<>();

        //adding to map
        map.put("joe", 19);
        map.put("jos", 21);

        //printing map
        System.out.println(map);

        //getting value by key
        System.out.println(map.get("jos"));

        //contains key
        System.out.println(map.containsKey("joe"));

        //contains value
        System.out.println(map.containsValue(19));


    }
}
