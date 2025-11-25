import java.util.stream.IntStream;

/*
    When we want to work with primitive types we can use primitive types streams i.e
        IntStream
        FloatStream
        DoubleStream

        The benefit of primitive streams is that we can use two additional methods i.e range and rangeClose
        In rangeClose() both values are inclusive
        while in range first value is inclusive and the other is exclusive.
        and all the methods from reference streams are applied to it.
 */
public class PrimitiveTypesStreams {
    public static void show(){
        IntStream.range(1, 10)
                .forEach(value -> System.out.println(value));

        IntStream.rangeClosed(1, 10)
                .forEach(value -> System.out.println(value));
    }
}
