package com.srm.helloapp;

public class HelloApp5 {
	

	 public static void main(String[] args) {

	     // Check if no arguments are provided
	     if (args.length == 0) {
	         System.out.println("Hello, World!");
	     } else {
	         StringBuilder names = new StringBuilder();

	         // Enhanced for loop to iterate through arguments
	         for (String name : args) {
	             // Add comma only if it's not the first element
	             if (names.length() > 0) {
	                 names.append(", ");
	             }
	             names.append(name);
	         }

	         // Print greeting
	         System.out.println("Hello, " + names + "!");
	     }
	 }
}

