/*
    Sometimes we want to iterate/loop over an array/list. So in our current implementation we can't iterate
    over list of objects. So we need to use iterator.
 */
public class Main {
    public static void main(String[] args) {
        var list = new GenericList<String>();
        list.add("a");
        list.add("b");
        list.add("c");

        for(var item: list)
            System.out.println(item);
    }
}