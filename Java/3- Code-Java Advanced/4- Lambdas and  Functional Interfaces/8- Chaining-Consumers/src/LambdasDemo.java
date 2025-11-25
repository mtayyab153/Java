import java.util.List;
import java.util.function.Consumer;

/*
    Consumer interface has a default method(andThem) which is used to chain consumers i.e run different
    task in sequence.
    let say we want to iterate over list in upper and lower case so we cna use it.
 */
public class LambdasDemo {
    public static void show(){
        List<String> list = List.of("a", "b", "c");
        Consumer<String>  print = item -> System.out.println(item);
        Consumer<String>  printUpperCase = item -> System.out.println(item.toUpperCase());

        list.forEach(print.andThen(printUpperCase));
    }
}
