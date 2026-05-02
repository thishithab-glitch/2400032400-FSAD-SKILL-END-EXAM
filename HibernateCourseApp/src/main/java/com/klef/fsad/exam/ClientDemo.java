package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // Step 1: Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // Step 2: Open session
        Session session = factory.openSession();

        // -------------------------
        // I. INSERT OPERATION
        // -------------------------
        session.beginTransaction();

        Course c = new Course(
                "Java Full Stack",
                "Spring Boot + React",
                new Date(),
                "ACTIVE"
        );

        session.save(c);   // insert into DB

        session.getTransaction().commit();

        System.out.println("Inserted Course ID: " + c.getId());

        // -------------------------
        // II. VIEW BY ID
        // -------------------------
        int id = c.getId();

        Course course = session.get(Course.class, id);

        if (course != null) {
            System.out.println("\nCourse Details:");
            System.out.println("ID: " + course.getId());
            System.out.println("Name: " + course.getName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Date: " + course.getDate());
            System.out.println("Status: " + course.getStatus());
        } else {
            System.out.println("Course not found!");
        }

        // Step 3: Close
        session.close();
        factory.close();
    }
}