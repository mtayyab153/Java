/*
    Let's say we want to implement a class that stores a list of numbers, and later on decide to
    implement another class that stores  a user list. So we cannot use the numbers list class. We have to make a separate
    class for it.
    So generics helps us to achieve this goal.
    There's is one poor solution which we will look next but it has some problems.
 */
public class List {
    private int[] items = new int[10];
    private int count;

    public void add(int item){
        items[count++] = item;
    }

    public int get(int index){
        return items[index];
    }
}
