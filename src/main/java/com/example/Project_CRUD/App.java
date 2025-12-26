package com.example.Project_CRUD;

import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ProductDAO dao = new ProductDAO();

//        // INSERT
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setDescription("HP Pavilion");
        p1.setPrice(65000);
        p1.setQuantity(5);
        dao.saveProduct(p1);

        Product p2 = new Product();
        p2.setName("Mouse");
        p2.setDescription("Wireless Mouse");
        p2.setPrice(1200);
        p2.setQuantity(20);
        dao.saveProduct(p2);

        // UPDATE
        Product update = new Product();
        update.setId(1);
        update.setPrice(63000);
        dao.updateProduct(update);

        // READ BY ID
        Product p = dao.getProductById(1);
        System.out.println(p.getName() + " " + p.getPrice());

        // READ ALL
        List<Product> list = dao.getAllProducts();
        for (Product prod : list) {
            System.out.println(prod.getId() + " " + prod.getName() + " " + prod.getQuantity());
        }

        // DELETE
        dao.deleteProduct(2);

        System.out.println("Product CRUD Completed");
    }

    }

