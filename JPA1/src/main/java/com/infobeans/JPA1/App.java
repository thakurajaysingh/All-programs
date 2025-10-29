package com.infobeans.JPA1;

import com.infobeans.JPA1.Entities.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MyUnit");
        EntityManager em = emf.createEntityManager();


        // CREATE
//        em.getTransaction().begin();
//        Employee emp1 = new Employee("ajay", 6000.0);
//        em.persist(emp1);
//        em.getTransaction().commit();
//        System.out.println("done");
//        
//        
//        Employee found = em.find(Employee.class, emp1.getId());
//        if (found != null) {
//            System.out.println("👉 Read Employee: " + found.getId() + " | " 
//                               + found.getName() + " | " + found.getSalary());
//        }
        
        
//        em.getTransaction().begin();
//      
//        Employee toUpdate = em.find(Employee.class, 1);
//        if (toUpdate != null) {
//            toUpdate.setSalary(456666.0);
//            toUpdate.setName("abc");
//            em.merge(toUpdate); // not strictly required if entity is managed
//        }
//        em.getTransaction().commit();
//        System.out.println("✏️ Employee Updated!");
     
       
        
        em.getTransaction().begin();
        Employee toDelete = em.find(Employee.class, 1);
        if (toDelete != null) {
            em.remove(toDelete);
        }
        em.getTransaction().commit();
        System.out.println("🗑️ Employee Deleted!"); 
        
        
    }
}
