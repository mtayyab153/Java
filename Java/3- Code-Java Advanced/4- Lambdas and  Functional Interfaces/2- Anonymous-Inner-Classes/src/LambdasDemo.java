/*
    Sometimes we doesn't want create an explicit class to implement an interface.so we have two options i.e
        1. Use Anonymous inner classes
        2. Use Lambdas Expression
        So in this project we will not create a consolePrinter class and will use the anonymous inner class.

 */
public class LambdasDemo {
    public static void show(){
        greet(new Printer() {
            @Override
            public void print(String message) {
                System.out.println(message);
            }
        });
    }

    public static void greet(Printer printer){
        printer.print("Hello World!");
    }
}
