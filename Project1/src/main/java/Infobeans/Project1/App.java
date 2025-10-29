package Infobeans.Project1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import Infobeans.Project1.Student;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        // Create Session
        Session session = factory.getCurrentSession();

        try {
            // Create Student object
            Student tempStudent = new Student(102,"ajay", "indore");

            // Start transaction
            session.beginTransaction();

            // Save the student object
            session.save(tempStudent);

            // Commit transaction
            session.getTransaction().commit();

            System.out.println("Student saved successfully!");
        } finally {
            factory.close();
        }
    }
}
