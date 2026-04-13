package com.srm.helloapp;

public class HelloApp9 {

    // Recursive Method to calculate factorial
    public static int factorial(int n) {
        if (n == 0) { // Base case
            return 1;
        } else {
            return n * factorial(n - 1); // Recursive case
        }
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + " is: " 
                           + factorial(number));
    }
}
