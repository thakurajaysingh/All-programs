package com.infobeans.finaldemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Hello world!
 *
 */
@Configuration
@ComponentScan(basePackages = "com.infobeans.finaldemo")
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        ApplicationContext ap=new AnnotationConfigApplicationContext(App.class);
        
        Consumer c=(Consumer)ap.getBean(Consumer.class);
          c.doService();
       
    }
}
