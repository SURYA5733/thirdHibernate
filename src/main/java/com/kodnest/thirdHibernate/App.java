package com.kodnest.thirdHibernate;

import java.util.Scanner;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        // Hibernate 7 steps
        
        
        // step1 and 2 completed
        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        // step3 
        Session session=factory.openSession();
        
        // step4
        Transaction transaction=session.beginTransaction();
        
        // step5
        Student obj=session.get(Student.class, 4);
        if(obj!=null) {
        	session.remove(obj);
        	System.out.println("Student deleted successfully");
        } else {
        	System.out.println("Student does not exist");
        }
        
        // step6
        transaction.commit();
        
        // step7
        session.close();
        factory.close();
        
        
    }
}
