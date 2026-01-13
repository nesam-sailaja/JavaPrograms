package com.version1;

import java.util.Scanner;

public class RelationalExample2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter x value:");
		int x=sc.nextInt();
		
		System.out.println("Enter y value:");
		int y=sc.nextInt();
		
		System.out.println(x==y);
		System.out.println(x!=y);
		System.out.println(x<y);
		System.out.println(x>y);
		System.out.println(x<=y);
		System.out.println(x>=y);

	}

}
