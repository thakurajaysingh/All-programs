package com.infobeans.Association;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
  StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        
        SessionFactory sessionfactory= new MetadataSources(registry).buildMetadata().buildSessionFactory();
       
        
        Session session=sessionfactory.openSession();
        System.out.println("hibernate is ready");
          
  Transaction tx=session.beginTransaction();
  
//     Laptop laptop1=new Laptop(1111,"lenovo");
//     
//     Student s1=new Student();
//     s1.setRollno(101);
//     s1.setName("deepika");
//     s1.setMarks(98);
//     s1.setLaptop(laptop1);
//     session.persist(s1);
  
  
//  Laptop laptop2=new Laptop(2222,"dell");
//  
//  Student s1=new Student();
//s1.setRollno(102);
//s1.setName("rashmika");
//s1.setMarks(78);
//s1.setLaptop(laptop2);
//session.persist(s1);
    
//  Student obj=session.get(Student.class,101);
//  
//  System.out.println("NAME"+obj.getName());
//  System.out.println("LAPTOP NAME"+obj.getLaptop().getName());
  
  
  
  
  // delete
  
//  Student s=session.get(Student.class, 101);
//  
//  if(s!=null)
//  {
//  session.remove(s);
//  System.out.println("deleted");
//  }else
//  {
//	  System.out.println("NOT FOUND");
//  }  

  
  
  //update
//  Student s=session.get(Student.class, 102);
//  s.setName("rashmika ji");
//  s.getLaptop().setName("new laptop");
  
//  if(s!=null)
//	  {
//	  session.merge(s);
//	  System.out.println("updated");
//	  }else
//	  {
//		  System.out.println("NOT FOUND");
//	  }  
//  
  
  
  // only laptop 
//  Laptop obj=session.get(Laptop.class,2222);
//
//  System.out.println(obj);
  
  
  // from here bidirectional code started
//  Laptop obj=new Laptop();
//  obj.setId(6662);
//  obj.setName("hp");
//  Student s=new Student();
//  s.setRollno(102);
//  s.setName("rashmika");
//  s.setMarks(98);
//  s.setLaptop(obj);
//  obj.setStudent(s);
//  
//  session.persist(obj);
  
  
  
  
  
//  Laptop obj=session.get(Laptop.class,2222);
//  
//    System.out.println(obj.getStudent().getName());
  
  
  
  
  
//  Student s1=new Student();
//  s1.setRollno(109);
//  s1.setName("bahubali");
//  s1.setMarks(83);
//  s1.setLaptop(null);
//  session.persist(s1);
  
  Laptop obj=new Laptop();
obj.setId(6442);
obj.setName("hp1");
  Student s1=session.get(Student.class,105);
    s1.setLaptop(obj);
  
    session.merge(s1);
  tx.commit();
  session.close();
  sessionfactory.close();
            
        
    }
}
