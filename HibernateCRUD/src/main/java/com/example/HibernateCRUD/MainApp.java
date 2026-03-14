package com.example.HibernateCRUD;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Product p3 = new Product("Keyboard", "Accessories", 500, 10);
        Product p4 = new Product("Mouse", "Accessories", 300, 15);
        Product p5 = new Product("Monitor", "Display", 15000, 5);

        session.save(p3);
        session.save(p4);
        session.save(p5);

        System.out.println("3 Products inserted successfully");

        // RETRIEVE (SELECT)
//        System.out.println("\nAll Products:");
//        List<Product> products = session.createQuery("FROM Product", Product.class).list();
//
//        for (Product p : products) {
//            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice() + " " + p.getQuantity());
//        }

        // UPDATE (Update Mouse price)
//     // UPDATE
//        Product productToUpdate = session.get(Product.class, 2);
//
//        if (productToUpdate != null) {
//            productToUpdate.setPrice(350);
//            session.update(productToUpdate);
//            System.out.println("Mouse price updated successfully");
//        } else {
//            System.out.println("Product not found");
//        }


//     // DELETE
//        Product productToDelete = session.get(Product.class, 1);
//
//        if (productToDelete != null) {
//            session.delete(productToDelete);
//            System.out.println("Product deleted successfully");
//        } else {
//            System.out.println("Product not found");
//        }
//
//        tx.commit();
//        session.close();
//        factory.close();
    }
}