package com.infobeans.SpringDemo;

import org.springframework.context.annotation.Bean;

public class Employee implements Person {

	int id;
	String name;
	@Override
	public void hello() {
		// TODO Auto-generated method stub
		
		System.out.println("this is hello from Employee");
	}

	
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}


	@Bean
	public Employee getEmployee()
	{
		return new Employee(101,"rashmika");
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}


	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
}
