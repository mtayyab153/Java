import java.util.function.Function;

public class LambdasDemo {
    public static void show(){
        Function<String, String> replaceColon = str -> str.replace(":", "=");
        Function<String, String> addCurlyBraces = str -> "{ " + str + " }";

        //1st method
        var result = replaceColon
                                .andThen(addCurlyBraces)
                                .apply("key:value");
        System.out.println(result);

        //2nd method
        result = addCurlyBraces.compose(replaceColon).apply("key:value");
        System.out.println(result);
    }
}
