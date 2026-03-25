package com.fsad;

import com.fsad.dao.ProductDAO;
import com.fsad.model.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT DATA
        dao.insert(new Product("Laptop", "Electronics", 80000, 5));
        dao.insert(new Product("Phone", "Electronics", 20000, 10));
        dao.insert(new Product("Shoes", "Fashion", 3000, 20));
        dao.insert(new Product("Watch", "Fashion", 5000, 15));
        dao.insert(new Product("Tablet", "Electronics", 25000, 8));
        dao.insert(new Product("Bag", "Fashion", 1500, 12));

        dao.sortByPriceAsc();
        dao.sortByPriceDesc();
        dao.sortByQuantity();
        dao.pagination();
        dao.aggregate();
        dao.priceRange();
        dao.likeQuery();
    }
}