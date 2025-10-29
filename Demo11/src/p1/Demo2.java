package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee11 {

	private int id;
	private String name;
	private int salary;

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

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Employee11(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee11 other = (Employee11) obj;
		return id == other.id && Objects.equals(name, other.name) && salary == other.salary;
	}

	@Override
	public String toString() {
		return "Employee11 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

}

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employee e1=new Employee(101,"abc",98000);
//		Employee e2=new Employee(102,"xyz",48000);
//		Employee e3=new Employee(103,"www",8000);
//	List<Employee> l1 = new ArrayList<>();
//		l1.add(e1);
//		l1.add(e2);
//		l1.add(e3);
//				System.out.println(l1);
//	
//		l1.stream().forEach(x->System.out.println(x));
//		l1.stream().forEach(x->System.out.println(x.getName()));
//		l1.stream().forEach(x->x.setSalary(x.getSalary()+5000));
//		l1.stream().forEach(x->System.out.println(x.getName()+" "+x.getSalary()));
		
		
		
		Integer x[]= {12,14,35,67,87};
		
		List<Integer> l=Arrays.asList(x);
				long c=l.stream().filter(y->y%2==0).count();
		System.out.println(c);
		

	}
}
