package com.srm.helloapp;

import java.util.Scanner;

public class Addition {
	int a, b;
	public void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum = " + sum);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Addition obj = new Addition ();
		System.out.print("Enter first number:");
		int x = sc.nextInt();
		System.out.print("Enter second number:");
		int y = sc.nextInt();
		obj.add(x, y);;
		sc.close();
	}
}
