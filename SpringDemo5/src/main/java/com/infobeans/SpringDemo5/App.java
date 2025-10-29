package com.infobeans.SpringDemo5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
//        Person p=new Employee();
//        p.hello();
        
          ApplicationContext ap=new AnnotationConfigApplicationContext(Employee.class);
        Person p=(Person)ap.getBean("getEmployee");
        p.hello();
        ApplicationContext ap1=new AnnotationConfigApplicationContext(Manager.class);
        Person p1=(Person)ap1.getBean("getManager");
        p1.hello();
        
    }
}
