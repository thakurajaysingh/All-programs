package com.infobeans.PersonPassport;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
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
  StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure().build();
        
        SessionFactory sessionfactory= new MetadataSources(registry).buildMetadata().buildSessionFactory();
       
        
        Session session=sessionfactory.openSession();
        session.close();
    }
}
