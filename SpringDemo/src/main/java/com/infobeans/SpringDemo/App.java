package com.infobeans.SpringDemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
//          ApplicationContext ap=new ClassPathXmlApplicationContext("spring.xml");
//         Vhicle v=(Vhicle)ap.getBean("vh2");
//        v.running();
        
//        Student s1=new Student(101,"deepika");
//        System.out.println(s1);
//        Student s2=new Student();
//        s2.setId(102);
//        s2.setName("rashmika");
//        System.out.println(s2);
        
        ApplicationContext ap=new AnnotationConfigApplicationContext(Employee.class);    
        
        Person s1=(Person)ap.getBean("getEmployee");
        s1.hello();
        System.out.println(s1);
    }
}
