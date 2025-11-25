package com.company;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        /*
        arrays have fixed size. if we create an array then we can't add or remove elements
        from arrays. For adding we have to use collections which we will talk later.

        syntax 1:
          datatype[] identifier = new datatype[length]
        syntax 2:
          datatype[] identifier = values
        */

        /*
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;
        numbers[3] = 4;
        numbers[4] = 5;


        System.out.println(Arrays.toString(numbers));

         */


    /*
        int[] nums = {10, 22, 31 , 14, 15};
        System.out.println(Arrays.toString(nums));
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

     */

        int[] array1 = {1,2,3,4,5,6,7,17,20};
        for (int num: array1){
            if (num % 2 == 0){
                System.out.println(num + " IS EVEN");
            }else {
                System.out.println(num + " IS ODD");
            }
        }
    }
}
