/*
    Collections is inherited form Iterable. It means that we can loop through it.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class CollectionsDemo {
    public static void show(){
        Collection<String> collection = new ArrayList<String >();

        //add to collection single elements
        collection.add("a");
        collection.add("b");
        collection.add("c");

        //add to collection multiple elements
        Collections.addAll(collection, "e", "f");
        System.out.println(collection);

        //remove from collection
        collection.remove("b");
        System.out.println(collection);

        //contains method
        System.out.println(collection.contains("b"));

        //clear method
//        System.out.println(collection.clear(););

        //display collection
//        System.out.println(collection);

        //loop through collection
//        for (var item: collection)
//            System.out.println(item);
    }
}
