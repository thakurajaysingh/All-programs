package com.infobeans.Spring1;

import org.springframework.context.ApplicationContext;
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
        
        ApplicationContext ap=new ClassPathXmlApplicationContext("bean.xml");
        
       Student v1=(Student) ap.getBean("s1");
        System.out.println(v1);
    }
}
