package com.infobeans.JPADEMO;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        
        EntityManagerFactory factory=Persistence.createEntityManagerFactory("MyDemo");
    
        EntityManager em=factory.createEntityManager();
//        em.getTransaction().begin();
//        
//        Employee e=new Employee(106,"katappa",6555.99);
//        
//        em.persist(e);
//        
//        em.getTransaction().commit();
           
//         Employee x=em.find(Employee.class, 101);
//         System.out.println(x.getName()+" and "+x.getSalary());
        
        
//        em.getTransaction().begin();
//        
//        Employee e=em.find(Employee.class,101);
//          em.remove(e);
//        System.out.println("banda deleted");
//        em.getTransaction().commit();
        
        
        
//        em.getTransaction().begin();
//        
//           Employee e=em.find(Employee.class,102);
//           
//           e.setName("rashmika jiiiiiii");
//          e.setSalary(455555);
//          
//        em.getTransaction().commit();
     
        
        
//        String q="from Employee";
//        
//        Query query=em.createQuery(q);
//        List<Employee> l=query.getResultList();
//        
//        for(Employee x:l)
//        {
//        	
//        	System.out.println(x.getName()+" and "+x.getSalary());
//        }
      
        
//        String q=" from Employee  where salary>:sl";
//     
//      Query query=em.createQuery(q);
//      query.setParameter("sl", 10000);
//      List<Employee> l=query.getResultList();
//      
//      for(Employee x:l)
//      {
//      	
//      	System.out.println(x.getName()+" and "+x.getSalary());
//      }  
        
        
        
//        em.getTransaction().begin();
//        
//        
//        
//      String q=" delete from Employee  where name='deepika'";
//        String q=" delete from Employee  where name=:n1";
//        Query query=em.createQuery(q);
//        query.setParameter("n1", "mahima");
//       
//           int x=query.executeUpdate();
//           if(x>0)
//           {
//        	System.out.println("deleted");   
//        	   
//           }
//           else
//           {
//        	   System.out.println("NOT found");
//           }
//        em.getTransaction().commit();
        
    
        
//        
//        String q="select sum(salary) from Employee";
//      
//        Query query=em.createQuery(q);
//        
//      double result= (double) query.getSingleResult();
        
        
        //System.out.println(result);
        
        
        
//        String q="select name from Employee";
//        Query query=em.createQuery(q);
//        
//        List<String> l=query.getResultList();
//        
//        
//        for(String x:l)
//        {
//        	
//        	System.out.println(x);
//        }
        
        
//        String q="select name,salary from Employee";
//        Query query=em.createQuery(q);
//        
//        List<Object[]> l=query.getResultList();
//        
//        for(Object y[]:l)
//        {
//        	
//        	System.out.println(y[0]+" and "+y[1]);
//        }
        
        
        
        em.close();
        factory.close();
        
    }
}
