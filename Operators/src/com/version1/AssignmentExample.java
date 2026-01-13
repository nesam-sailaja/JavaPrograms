package com.version1;

import java.util.Scanner;

public class AssignmentExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter x value:");
		int x=sc.nextInt();
		
		System.out.println("Enter y value:");
		int y=sc.nextInt();
		
		//x = x+y;
		x += y;
		System.out.println(x);
		//x = x-y;
		x -=y;
		System.out.println(x);
		//x = x*y;
		x *= y;
		System.out.println(x);
		//x = x/y;
		x /=y;
		System.out.println(x);
		//x = x%y;
		x %=y;
		System.out.println(x);
	}

}
