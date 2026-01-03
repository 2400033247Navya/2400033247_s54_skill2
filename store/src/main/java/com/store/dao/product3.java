package com.klu.store.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.store.entity.Product;
import com.klu.store.util.ProductUtil;

public class ProductDAO {

    public void saveProduct(Product product) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(product);

        tx.commit();
        session.close();
    }

    public Product getProduct(int id) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Product p = session.get(Product.class, id);
        session.close();
        return p;
    }

    public void updateProduct(Product product) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.update(product);

        tx.commit();
        session.close();
    }

    public void deleteProduct(int id) {
        Session session = ProductUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = session.get(Product.class, id);
        if (p != null) {
            session.delete(p);
        }

        tx.commit();
        session.close();
    }
}