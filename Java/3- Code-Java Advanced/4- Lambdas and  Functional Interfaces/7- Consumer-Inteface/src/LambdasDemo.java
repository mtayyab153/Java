import java.util.List;

/*
    There are two ways to iterate over list i.e for and foreach with consumer.
    imperative paradigm: How it should be done.
    declarative paradigm: What should be done.
 */
public class LambdasDemo {
    public static void show(){
        List<Integer> list = List.of(1,2,3);

        //imperative paradigm
        for (var item: list)
            System.out.println(item);

        //declarative paradigm:
        list.forEach(item -> System.out.println(item));
        list.forEach(System.out::println);

    }
}
