package com.company;

public class Main {

    public static void main(String[] args) {
        /*
        same as C/C++ i.e &&, ||, !
         */

//        int score = 90;
//        boolean isPass = score > 50 && score <= 100;
//        System.out.println(isPass);

//        int temp = 22;
//        boolean isWarm = temp > 20 && temp < 30;
//        System.out.println(isWarm);

//        int score = 30;
//        boolean isWinner = score > 30 || score < 100;
//        System.out.println(isWinner);

//        boolean hasHighIncome = true;
//        boolean hasGoodCredit = true;
//        boolean isEligible = hasGoodCredit || hasGoodCredit;
//        System.out.println(isEligible);

        boolean hasHighIncome = true;
        boolean hasGoodCredit = true;
        boolean hasCriminalRecord= false;
        boolean isEligible = (hasGoodCredit || hasGoodCredit) && !hasCriminalRecord;
        System.out.println(isEligible);
    }
}
