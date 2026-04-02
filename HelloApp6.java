package com.srm.helloapp;

public class HelloApp6 {


	 public static void main(String[] args) {

	     // Check if no arguments are provided
	     if (args.length == 0) {
	         System.out.println("Hello, World!");
	     } else {

	         StringBuilder nameBuilder = new StringBuilder();

	         // Enhanced for loop to append names with delimiter
	         for (String name : args) {
	             nameBuilder.append(name).append(", ");
	         }

	         // Remove trailing ", "
	         if (nameBuilder.length() > 0) {
	             String names = nameBuilder.substring(0, nameBuilder.length() - 2);
	             System.out.println("Hello, " + names + "!");
	         }
	     }
	 }
}

