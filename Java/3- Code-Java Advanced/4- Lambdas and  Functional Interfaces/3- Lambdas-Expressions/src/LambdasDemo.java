/*
    The second option is to use lambdas expressions .
    Lambdas expressions are objects that represent the anonymous classes.
    we can also store labmdas expressins in variables.
    syntax:
    (args) -> {}
    arg -> single statement
    {} -> {}
 */
public class LambdasDemo {
    public static void show(){
        greet(message -> System.out.println(message));
        Printer printer = message -> System.out.println(message);
    }

    public static void greet(Printer printer){
        printer.print("Hello World!");
    }
}