/*
    as list is derived from collection so it contains all the methods from collection.
    we can access list through index.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {
    public static void show(){
        List<String> list = new ArrayList<>();

        //adding to list
        Collections.addAll(list, "a", "b", "c","d", "a");
        System.out.println(list);

        //accessing by index
        System.out.println(list.get(0));
        System.out.println(list.get(2));

        //replacing list element
        list.set(1, "b+");
        System.out.println(list);

        //remove from list
        list.remove(1);
        System.out.println(list);

        //indexOf()
        System.out.println(list.indexOf("a"));

        //lastIndexOf()
        System.out.println(list.lastIndexOf("a"));

    }
}
