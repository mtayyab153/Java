package com.company;

public class Main {

    public static void main(String[] args) {
        helloWorld();

        int result = summation(12, 8);
        System.out.println(result);

        //System.out.println(summation(4, 5));
    }

    public static void helloWorld() {
        System.out.println("hello world!!!");
    }

    public static int summation(int a, int b) {
        return a + b;
    }


}


