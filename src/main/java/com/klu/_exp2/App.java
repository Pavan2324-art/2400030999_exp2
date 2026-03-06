package com.klu._exp2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        try (Session session = factory.openSession()) {
            // TASK 3: INSERT RECORDS
            Transaction tx = session.beginTransaction();
            session.persist(new Product("Laptop", "i7, 16GB", 1200.0, 5));
            session.persist(new Product("Mouse", "Wireless", 25.0, 20));
            tx.commit();

            // TASK 4: RETRIEVE BY ID
            Product p = session.get(Product.class, 1);
            System.out.println("Retrieved: " + p.getName());

            // TASK 5: UPDATE
            session.beginTransaction();
            if (p != null) {
                p.setPrice(1150.0);
                p.setQuantity(4);
            }
            session.getTransaction().commit();

            // TASK 6: DELETE (Example: ID 2)
            session.beginTransaction();
            Product discontinued = session.get(Product.class, 2);
            if (discontinued != null) {
                session.remove(discontinued);
            }
            session.getTransaction().commit();
        } finally {
            factory.close();
        }
    }
}