import java.util.function.Predicate;

public class LambdasDemo {
    public static void show(){
        Predicate<String> hasLeftBrace = str -> str.startsWith("{");
        Predicate<String> hasRightBrace = str -> str.endsWith("}");

        Predicate<String> res = hasLeftBrace.and(hasRightBrace);
        System.out.println(res.test("{key:value}"));

        Predicate<String> res2 = hasLeftBrace.or(hasRightBrace);
        System.out.println(res2.test("{key:value}"));

//        Predicate<String> res3 = hasLeftBrace.negate(hasRightBrace);
//        System.out.println(res3.test("{key:value}"));

    }
}
