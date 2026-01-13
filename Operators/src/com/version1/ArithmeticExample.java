package com.version1;

import java.util.Scanner;

public class ArithmeticExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter x value:");
		int x=sc.nextInt();
		
		System.out.println("Enter y value:");
		int y=sc.nextInt();
		
		System.out.println("Addition is: "+(x+y));
		System.out.println("Subtraction is: "+(x-y));
		System.out.println("Multiplication is: "+(x*y));
		System.out.println("Division is: "+(x/y));
		System.out.println("Modulus is: "+(x%y));

	}

}
