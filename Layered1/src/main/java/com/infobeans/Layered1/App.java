package com.infobeans.Layered1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.infobeans.Layered1.controller.EmpController;

/**
 * Hello world!
 *
 */
@Configuration
@ComponentScan(basePackages = "com.infobeans.Layered1")
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext ap=new AnnotationConfigApplicationContext(App.class);
   
           EmpController c=(EmpController)ap.getBean(EmpController.class);
           
           c.registerUser();
    }
}
