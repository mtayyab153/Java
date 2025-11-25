package com.company;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int firstNumber, secondNumber;
        String option;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        firstNumber = scanner.nextInt();

        System.out.print("Enter operation: ");
        option = scanner.next();

        System.out.print("Enter second number: ");
        secondNumber = scanner.nextInt();

        calculateResult(firstNumber, secondNumber, option);


    }

    public static void calculateResult(int firstNumber, int secondNumber, String option) {
        int result;
        switch (option) {
            case "+" -> {
                result = firstNumber + secondNumber;
                System.out.println("Result is: " + result);
            }
            case "-" -> {
                result = firstNumber - secondNumber;
                System.out.println("Result is: " + result);
            }
            case "*" -> {
                result = firstNumber * secondNumber;
                System.out.println("Result is: " + result);
            }
            case "/" -> {
                result = firstNumber / secondNumber;
                System.out.println("Result is: " + result);
            }
            case "%" -> {
                result = firstNumber % secondNumber;
                System.out.println("Result is: " + result);
            }
            default -> System.out.println("Operation Failed!!!");
        }
    }
}
