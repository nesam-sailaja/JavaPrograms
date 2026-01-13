package com.versiion2;
public class Employee {
	int id;
	String name;
	double salary;
	static String company; //static variable
	public void getDetails() {
		System.out.println(id+" "+name+" "+salary+" "+company);
	}
}
