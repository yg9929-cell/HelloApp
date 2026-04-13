package com.srm.helloapp;

import java.util.Scanner;

public class HelloApp12 {

    // Method to calculate number of rounds
    public static double calculateRounds(double a, double b, double c) {
        double perimeter = a + b + c;   // triangle perimeter
        double distance = 5000;         // 5 km = 5000 meters
        return distance / perimeter;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter side 1 (in meters): ");
        double a = sc.nextDouble();

        System.out.print("Enter side 2 (in meters): ");
        double b = sc.nextDouble();

        System.out.print("Enter side 3 (in meters): ");
        double c = sc.nextDouble();

        // Calling method
        double rounds = calculateRounds(a, b, c);

        // Output
        System.out.println("The athlete must complete " + rounds + " rounds to cover 5 km.");

        sc.close();
    }
}