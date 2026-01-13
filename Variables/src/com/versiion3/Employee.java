package com.versiion3;
public class Employee {
	int id;
	String name;
	double salary;
	final static String company="Codegnan IT Solutions"; //final static variable
	public void getDetails() {
		System.out.println(id+" "+name+" "+salary+" "+company);
	}
}
