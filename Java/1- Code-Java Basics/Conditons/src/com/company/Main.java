package com.company;

public class Main {

    public static void main(String[] args) {
        int temperature = 22;

        if (temperature > 30){
            System.out.println("Too Hot");
        }
        else if(temperature > 20)
            System.out.println("Moderate");
        else
            System.out.println("Cold");
    }
}
