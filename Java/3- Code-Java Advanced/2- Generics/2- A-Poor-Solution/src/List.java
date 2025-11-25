/*
   One solution is to use Object class that can store any type of values i.e both primitive & reference types.
   First problem is: if we expect the method to return an int so we would cast it to an int but it returns an object.
   Second problem is: if we expect to return int but it returns string so that would be problematic.
 */
public class List {
    private Object[] items = new Object[10];
    private int count;

    public void add(int item){
        items[count++] = item;
    }

    public Object get(int index){
        return items[index];
    }
}