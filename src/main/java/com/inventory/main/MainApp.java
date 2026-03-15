package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Product
        Product p1 = new Product("Laptop","Gaming Laptop",80000,5);
        dao.saveProduct(p1);

        System.out.println("Product inserted successfully");
    }
}