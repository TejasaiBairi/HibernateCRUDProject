package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class DeleteProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, 3);

        if(product != null) {

            session.delete(product);

            System.out.println("Product deleted successfully");

        }

        tx.commit();

        session.close();
    }
}