import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

/*
    There are four ways to create streams i.e
        1. From Collections
        2. From Arrays
        3. From arbitrary no of objects
        4. Finite/Infinite Streams
 */
public class CreatingStreams {
    //Streams from Collections:

//    public staic void show(){
//        Collection<Integer> x;
//        x.stream();
//
//        var list = new ArrayList<>();
//        list.stream();
//    }


    //Steams from Arrays:
    public static void display(){
        int[] numbers = {1, 2, 3, 4};
        Arrays.stream(numbers)
                .forEach(n -> System.out.println(n));
    }

    //Streams form objects
    public static void disp(){
        Stream.of(1, 2)
                .forEach(n -> System.out.println(n));
    }

    //InFinite Streams
    public static void fun(){
        Stream.generate(() -> Math.random())
                .forEach(n -> System.out.println(n));
    }

    //Finite Streams
    public static void test(){
        Stream.generate(() -> Math.random())
                .limit(3)
                .forEach(n -> System.out.println(n));
    }
}
