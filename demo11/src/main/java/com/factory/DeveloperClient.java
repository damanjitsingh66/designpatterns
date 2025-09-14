package com.factory;

public class DeveloperClient {
	
	public static void main(String[] args) {
		
		Employee employee = EmployeeFactory.getEmployee("ANDRIOD DEVELOPER");
		System.out.println("andriod developer salary: "+employee.salary());
		
		Employee employee1 = EmployeeFactory.getEmployee("WEB DEVELOPER");
		System.out.println("web developer salary: "+employee1.salary());
	}

} 
