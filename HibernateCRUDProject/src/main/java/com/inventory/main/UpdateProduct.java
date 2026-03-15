package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class UpdateProduct {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, 1);

        if(product != null) {

            product.setPrice(85000);
            product.setQuantity(8);

            session.update(product);

            System.out.println("Product updated successfully");

        }

        tx.commit();

        session.close();
    }
}