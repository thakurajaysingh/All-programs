package com.infobeans.SpringDemo6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Hello world!
 *
 */
@Configuration
@ComponentScan(basePackages = "com.infobeans.SpringDemo6")
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext ap=new AnnotationConfigApplicationContext(App.class);
        
        Employee e=(Employee)ap.getBean(Employee.class);
        e.welcome();
        System.out.println(e);
        System.out.println(e.hashCode());
        Employee e1=(Employee)ap.getBean(Employee.class);
        System.out.println(e1.hashCode());
    }
}
