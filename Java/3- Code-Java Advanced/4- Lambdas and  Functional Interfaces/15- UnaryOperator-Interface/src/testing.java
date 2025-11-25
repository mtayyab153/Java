import java.util.function.UnaryOperator;

public class testing {
    public static void show(){
        UnaryOperator<Integer> square = n -> n * n;
        UnaryOperator<Integer> increment = n -> n + 1;

        var result = square.andThen(increment).apply(3);
        System.out.println(result);
    }
}
