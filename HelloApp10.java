package com.srm.helloapp;

public class HelloApp10 {

    public static void main(String[] args) {

        // random number between 0.0 and 1.0
        double randomNumber1 = Math.random();
        double randomNumber2 = Math.random();
        System.out.println("The random numbers are " + randomNumber1 + 
                           " and " + randomNumber2);

        // random number 0.0 to 5.0
        double randomNumber3 = Math.random() * 5;
        System.out.println("The random number between 0 & 5.0 is " +
                           randomNumber3);

        // integer random number from 1 to 10
        int randomNumber4 = (int) (Math.random() * 10 + 1);
        System.out.println("The integer random number between 1 & 10 is " + 
                           randomNumber4);
    }
}