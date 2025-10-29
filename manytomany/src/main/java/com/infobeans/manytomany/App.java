package com.infobeans.manytomany;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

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
  
  
//  Product p1=new Product();
//  p1.setId(191);
//  p1.setName("LED");
//  p1.setPrice(600);
//  Product p2=new Product();
//  p2.setId(168);
//  p2.setName("TV");
//  p2.setPrice(60000);
//  
//  
//  
//  Order o1=new Order();
//  o1.setId(2210);
//  o1.setPurchaseDate(LocalDate.now());
//  
//  Set<Product> s=new HashSet<>();
//  s.add(p1);
//  s.add(p2);
//  o1.setProducts(s);
//  
//  Order o2=new Order();
//  o2.setId(33430);
//  o2.setPurchaseDate(LocalDate.now());
//  
//  o2.setProducts(s);
//  
//  session.persist(o1);
//  session.persist(o2);
  
  
  
  Order o=session.get(Order.class,2210);
  
  System.out.println(o.getPurchaseDate());
  
  Set<Product> x=o.getProducts();
  
  for(Product p:x)
  {
	  System.out.println(p.getName());
  }
  tx.commit();
  session.close();
  sessionfactory.close();
        
        
        
    }
}
