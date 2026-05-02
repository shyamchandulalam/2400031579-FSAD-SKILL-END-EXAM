package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        // Load Hibernate configuration
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        // Insert Example
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Vehicle v1 = new Vehicle("Car", "Sedan Car", new Date(), "Available");
        session.save(v1);

        tx.commit();
        session.close();

        // Update Example
        Session session2 = factory.openSession();
        Transaction tx2 = session2.beginTransaction();

        int updateId = 1; // Example ID
        Vehicle vehicleToUpdate = session2.get(Vehicle.class, updateId);

        if (vehicleToUpdate != null) {
            vehicleToUpdate.setName("Updated Car");
            vehicleToUpdate.setStatus("Sold");
            session2.update(vehicleToUpdate);
        }

        tx2.commit();
        session2.close();

        factory.close();
    }
}
