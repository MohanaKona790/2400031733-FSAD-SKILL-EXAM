package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

/**
 * AIM: To implement Hibernate Query Language (HQL) operations on a Restaurant
 * entity using a Maven Hibernate project.
 *
 * Operations:
 *   I.  Insert records using a persistent object.
 *   II. Update Name and Status based on ID using HQL named parameters.
 */
public class ClientDemo {

    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Restaurant.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    // ─────────────────────────────────────────────────────────
    // I. INSERT Records using Persistent Object
    // ─────────────────────────────────────────────────────────
    public static void insertRestaurant(Restaurant r) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(r);
            tx.commit();
            System.out.println("Inserted: " + r);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    // II. UPDATE Name and Status by ID using HQL Named Parameters
    // ─────────────────────────────────────────────────────────
    public static void updateRestaurant(int id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            String hql = "UPDATE Restaurant r SET r.name = :newName, r.status = :newStatus " +
                         "WHERE r.id = :restaurantId";

            Query query = session.createQuery(hql);
            query.setParameter("newName", newName);
            query.setParameter("newStatus", newStatus);
            query.setParameter("restaurantId", id);

            int rowsUpdated = query.executeUpdate();
            tx.commit();
            System.out.println(rowsUpdated + " record(s) updated for ID: " + id);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    // DISPLAY All Records using HQL SELECT
    // ─────────────────────────────────────────────────────────
    public static void displayAllRestaurants() {
        Session session = sessionFactory.openSession();
        try {
            String hql = "FROM Restaurant";
            Query<Restaurant> query = session.createQuery(hql, Restaurant.class);
            List<Restaurant> list = query.getResultList();
            System.out.println("\n===== All Restaurants =====");
            for (Restaurant r : list) {
                System.out.println(r);
            }
            System.out.println("===========================\n");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────────────────────────
    // MAIN METHOD
    // ─────────────────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("======== Hibernate HQL - Restaurant Demo ========\n");

        // --- I. Insert Records using Persistent Objects ---
        Restaurant r1 = new Restaurant("Spice Garden",    LocalDate.of(2018, 3, 15), "Open",             "Hyderabad", "Indian",    4.5);
        Restaurant r2 = new Restaurant("Pizza Palace",    LocalDate.of(2019, 7, 20), "Open",             "Bangalore", "Italian",   4.2);
        Restaurant r3 = new Restaurant("Dragon Wok",      LocalDate.of(2020, 1, 10), "Closed",           "Chennai",   "Chinese",   3.8);
        Restaurant r4 = new Restaurant("The Grill House", LocalDate.of(2021, 5, 5),  "Under Renovation", "Mumbai",    "BBQ",       4.0);
        Restaurant r5 = new Restaurant("Cafe Mocha",      LocalDate.of(2022, 9, 25), "Open",             "Pune",      "Cafe",      4.7);

        System.out.println("--- Inserting Records ---");
        insertRestaurant(r1);
        insertRestaurant(r2);
        insertRestaurant(r3);
        insertRestaurant(r4);
        insertRestaurant(r5);

        // Display all after insert
        displayAllRestaurants();

        // --- II. Update Name and Status using HQL Named Parameters ---
        System.out.println("--- Updating Records ---");
        updateRestaurant(1, "Spice Garden Premium", "Open");
        updateRestaurant(3, "Golden Dragon",        "Open");
        updateRestaurant(4, "The Grill House",      "Open");

        // Display all after update
        displayAllRestaurants();

        sessionFactory.close();
        System.out.println("======== Demo Completed ========");
    }
}
