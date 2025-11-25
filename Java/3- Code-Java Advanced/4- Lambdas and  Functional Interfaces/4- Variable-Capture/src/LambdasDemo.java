/*
    We can access local variables, static variables, and instance variables inside
    lambdas expressions and
 */
public class LambdasDemo {

    public static String postfix = "->";
    public static void show(){
        String prefix = "-";
//        greet(message -> System.out.println(prefix + message));
        greet(message -> System.out.println( message + postfix));

    }

    public static void greet(Printer printer){
        printer.print("Hello World!");
    }
}