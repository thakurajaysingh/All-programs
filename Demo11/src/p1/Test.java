package p1;

import java.util.*;

class MyNameSorting implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub

		return o1.getName().compareTo(o2.getName());
	}

}
//
//class MySalarySorting implements Comparator<Employee> {
//
//	@Override
//	public int compare(Employee o1, Employee o2) {
//		// TODO Auto-generated method stub
//
//		if (o1.getSalary() > o2.getSalary()) {
//			return -1;
//		} else if (o1.getSalary() < o2.getSalary()) {
//			return +1;
//		} else {
//			return 0;
//		}
//	}
//
//}

class Employee implements Comparable<Employee>
{
	private int id;
	private String name;
	private double salary;

	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, salary);
	}

	
	
	public boolean equals(Employee e)
	{
		
		return this.id==e.id && this.name.equals(e.name) && this.salary==e.salary;
	}

	public int compareTo(Employee o) {

		if (o.getId() > this.getId()) {
			return +1;

		} else if (o.getId() < this.getId()) {
			return -1;
		} else
			return 0;

	}
//		

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	

}






public class Test  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee(11, "deepika", 9000);
		Employee e2 = new Employee(112, "rashmika", 4000);
		Employee e3 = new Employee(3, "katappa", 98000);
		Employee e4 = new Employee(11, "deepika", 9000);

		TreeSet<Employee> t=new TreeSet<Employee>(( o1,  o2)->{
			
			if(o1.getSalary()>o2.getSalary())
				return -1;
			else if (o1.getSalary()<o2.getSalary())
				return +1;
			else
				return 0;
		});
		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		System.out.println(t);
		
		
		
		
		
	
		
		
//		
//		
//		
//		
//		for(Map.Entry<Integer,Employee> entry:m.entrySet()) 
//		{
//			
////			System.out.println(entry.getKey()+" and "+entry.getValue());
////			System.out.println(entry.getKey()+" and "+entry.getValue().getName());
//			if(entry.getValue().getSalary()>7000)
//			System.out.println(entry.getValue().getName());
//		
		//}
		
	
		
		
	
//		Hashtable<Integer,String> m=new Hashtable<Integer,String>();
//		m.put(101,"abc");
//	m.put(null, "xyz");
//		m.put(123, null);
//		System.out.println(m);
			
		
		
		
		
		
		
		
	
	}
}



//class MySort implements Comparator<Integer>
//{
//
//	@Override
//	public int compare(Integer o1, Integer o2) {
//		// TODO Auto-generated method stub
//		
//		if(o1<o2)
//			return +1;
//		else if(o1>o2)
//			return -1;
//		else
//			return 0;
//	}
	

//}
  
  
  
  
  

  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  

