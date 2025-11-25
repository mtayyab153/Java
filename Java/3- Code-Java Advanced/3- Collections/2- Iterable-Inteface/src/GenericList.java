import java.util.Iterator;

/*
    Now we can implement iterable interface and loop through the list. Remember we have to
    over-ride the iterator() method which we would see next.
 */
public class GenericList<T> implements Iterable<T>{
    private T[] items = (T[]) new Object[10];
    private int count;

    public void add(T item){
        items[count++] = item;
    }
    public T get(int index){
        return items[index];
    }

    @Override
    public Iterator<T> iterator() {
//        return null;
    }
}