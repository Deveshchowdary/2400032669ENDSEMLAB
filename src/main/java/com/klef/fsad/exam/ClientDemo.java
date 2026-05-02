package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {
        // Build SessionFactory from hibernate.cfg.xml
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        
        System.out.println("Executing Step I: Insert record using a persistent object...");
        insertRecord(sessionFactory);
        
        System.out.println("\nExecuting Step II: Update fields using HQL with positional parameters...");
        updateRecord(sessionFactory);
        
        sessionFactory.close();
    }
    
    public static void insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            // I. Insert records using a persistent object
            Ticket ticket = new Ticket();
            ticket.setId(101);
            ticket.setName("Standard Admission");
            ticket.setDate("2024-05-10");
            ticket.setStatus("Booked");
            
            session.save(ticket);
            
            transaction.commit();
            System.out.println("Record inserted successfully: " + ticket);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    public static void updateRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            
            // II. Update fields such as Name and Status based on the ID using HQL with positional parameters
            // Note: HQL uses entity class name and property names, not table/column names.
            String hql = "UPDATE Ticket set name = ?1, status = ?2 WHERE id = ?3";
            Query query = session.createQuery(hql);
            
            // Using positional parameters (1-based index in JPA/Hibernate 5+)
            query.setParameter(1, "VIP Admission");
            query.setParameter(2, "Confirmed");
            query.setParameter(3, 101);
            
            int result = query.executeUpdate();
            
            transaction.commit();
            System.out.println("Rows affected: " + result);
            System.out.println("Record updated successfully!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
