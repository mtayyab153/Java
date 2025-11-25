import java.util.*;

public class SetDemo {
    public static void show(){
        Set<String> set = new HashSet<>();

        set.add("sky");
        set.add("is");
        set.add("blue");
        set.add("blue");
        System.out.println(set);
    }

    public static void removeDuplicates(){
        Collection<String> collection = new ArrayList<>();
        Collections.addAll(collection, "a", "b", "v", "a" , "v");
        Set<String > set = new HashSet<>(collection);
        System.out.println(collection);

    }

    public static void setOperations(){
        Set<String> set1 = new HashSet<>(Arrays.asList("a", 'b', "c", "d"));
        Set<String> set2 = new HashSet<>(Arrays.asList("e", 'f', "a", "b"));

        //union
        set1.addAll(set2);
        System.out.println(set1);

        //intersection
        set1.retainAll(set2);
        System.out.println(set1);

        //difference
        set1.removeAll(set2);
        System.out.println(set1);


    }
}
