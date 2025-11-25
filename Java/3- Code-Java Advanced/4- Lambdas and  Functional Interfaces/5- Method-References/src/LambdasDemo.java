/*
    Sometimes we want to pass params to the existing mehtod of class. so we can use a nice syntax i.e
    Class/Object::Method
 */
public class LambdasDemo {
    public static void show(){
//        greet(message -> System.out.println( message));
        greet(System.out::println);

    }

    public static void greet(Printer printer){
        printer.print("Hello World!");
    }
}
