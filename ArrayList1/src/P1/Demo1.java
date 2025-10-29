package P1;

import java.util.ArrayList;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Employee e1=new Employee(101,"deepika",98000);
		Employee e2=new Employee(102,"rashmika",3000);
		Employee e3=new Employee(103,"katappa",9877);
		
		ArrayList<Employee> l=new ArrayList<Employee>();
		l.add(e1);
		l.add(e2);
		l.add(e3);
		System.out.println(l);
			
		for(Employee e:l)
		{
			
			
			if(e.getSalary()>10000)
			{
				System.out.println(e.getName());
			}
		}
	}

}
