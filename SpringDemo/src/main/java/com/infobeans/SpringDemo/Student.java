package com.infobeans.SpringDemo;

public class Student {

	int id;
	String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		System.out.println("setter for id is called");
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		System.out.println("setter for name is called");
		this.name = name;
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int id, String name) {
		super();
		System.out.println("constructor called");
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
	
}
