package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.query.Query;

import java.util.*;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // INSERT RECORDS
        Transport t1 = new Transport("Bus", new Date(), "Active", "Hyderabad", "Vijayawada", 500);
        Transport t2 = new Transport("Train", new Date(), "Delayed", "Chennai", "Bangalore", 700);
        Transport t3 = new Transport("Flight", new Date(), "On Time", "Delhi", "Mumbai", 5000);

        session.save(t1);
        session.save(t2);
        session.save(t3);

        tx.commit();


        Session session2 = HibernateUtil.getSessionFactory().openSession();

        String hql = "FROM Transport t WHERE t.name LIKE :namePattern";

        Query<Transport> query = session2.createQuery(hql, Transport.class);
        query.setParameter("namePattern", "%"); // fetch all records

        List<Transport> list = query.list();

        System.out.println("\n--- Transport Records ---");
        for (Transport t : list) 
        {
            System.out.println(
                t.getId() + " | " +
                t.getName() + " | " +
                t.getStatus() + " | " +
                t.getSource() + " -> " +
                t.getDestination() + " | Fare: " + t.getFare()
            );
        }

        session2.close();
    }
}