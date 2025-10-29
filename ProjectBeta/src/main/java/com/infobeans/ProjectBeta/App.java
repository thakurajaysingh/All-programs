package com.infobeans.ProjectBeta;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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
    public static void main( String[] args ) throws ParseException
    {
        System.out.println( "Hello World!" );
        StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        
       SessionFactory sessionfactory=new MetadataSources(registry).buildMetadata().buildSessionFactory();
    
       Session session=sessionfactory.openSession();
       Transaction tx=session.beginTransaction();
              
    
       Employee e=new Employee(1871,"aj","indore");
      session.persist(e);
tx.commit();
//       session.close();
       sessionfactory.close();
      System.out.println("done ho gaya");
    
    }
}
