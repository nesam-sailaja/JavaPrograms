package com.versiion3;
public class Test {
	public static void main(String[] args) {
		Employee obj1=new Employee();
		Employee obj2=new Employee();
		
		//Employee.company="Codegnan IT Solutions";
		
		obj1.id=420;
		obj1.name="sailaja";
		obj1.salary=45000.00;
		//obj1.company="Codegnan IT Solutions";
		
		obj2.id=430;
		obj2.name="sravani";
		obj2.salary=55000.00;
		//obj2.company="Jaffa Company"; //can't be modified
		
		obj1.getDetails();
		obj2.getDetails();
	}

}
