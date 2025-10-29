package com.infobeans.OneTomany;

import java.util.ArrayList;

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
        
        
        System.out.println( "Hello World!" );
        
        StandardServiceRegistry registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
              
              SessionFactory sessionfactory= new MetadataSources(registry).buildMetadata().buildSessionFactory();
             
              
              Session session=sessionfactory.openSession();
              System.out.println("hibernate is ready");
                
        Transaction tx=session.beginTransaction();
           Post p1=new Post();
        p1.setId(101);
        p1.setTitle("life");
        p1.setDescription("aasan he");
        
        Post p2=new Post();
        p2.setId(102);
        p2.setTitle("java");
        p2.setDescription("or bhi aasan he");
        
        ArrayList<Post> l=new ArrayList<Post>();
        l.add(p1);
        l.add(p2);
        User u=new User();
        u.setUserId(1111);
        u.setFirstName("deepika");
        u.setAddress("chennai");
        u.setPosts(l);
        
        p1.setUser(u);
        p2.setUser(u);
        session.persist(u);
        tx.commit();
        session.close();
        sessionfactory.close();
    }
}
