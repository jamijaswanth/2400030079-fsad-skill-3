package com.fsad.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.fsad.model.Product;
import com.fsad.util.HibernateUtil;

public class ProductDAO {

    // INSERT
    public void insert(Product p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        session.save(p);

        session.getTransaction().commit();
        session.close();
    }

    // SORT ASC
    public void sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("from Product order by price asc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        session.close();
    }

    // SORT DESC
    public void sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("from Product order by price desc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        session.close();
    }

    // SORT BY QUANTITY
    public void sortByQuantity() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("from Product order by quantity desc", Product.class).list();
        list.forEach(p -> System.out.println(p.getName() + " " + p.getQuantity()));

        session.close();
    }

    // PAGINATION
    public void pagination() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("from Product", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();
        list.forEach(p -> System.out.println(p.getName()));

        session.close();
    }

    // AGGREGATE
    public void aggregate() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = session.createQuery("select count(*) from Product", Long.class).uniqueResult();
        Double max = session.createQuery("select max(price) from Product", Double.class).uniqueResult();
        Double min = session.createQuery("select min(price) from Product", Double.class).uniqueResult();

        System.out.println("Total: " + count);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        session.close();
    }

    // WHERE
    public void priceRange() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product where price between 2000 and 30000", Product.class).list();

        list.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        session.close();
    }

    // LIKE
    public void likeQuery() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery(
                "from Product where name like 'P%'", Product.class).list();

        list.forEach(p -> System.out.println(p.getName()));

        session.close();
    }
}