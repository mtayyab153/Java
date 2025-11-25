import java.util.function.Predicate;

/*
    let say we have a string and we want to check if its length is greater than 5 or not.
 */
public class LambdasDemo {
    public static void show() {
        Predicate<String> isGreaterThan5 = str -> str.length() > 5;
        var result = isGreaterThan5.test("sky");
        System.out.println(result);

        result = isGreaterThan5.test("sky is awesome");
        System.out.println(result);
    }
}
