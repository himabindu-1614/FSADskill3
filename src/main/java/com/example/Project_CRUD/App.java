package com.example.Project_CRUD;

import java.util.List;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        ProductDAO dao = new ProductDAO();

        // INSERT PRODUCTS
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

        Product p3 = new Product();
        p3.setName("Keyboard");
        p3.setDescription("Mechanical Keyboard");
        p3.setPrice(2500);
        p3.setQuantity(15);
        dao.saveProduct(p3);

        Product p4 = new Product();
        p4.setName("Monitor");
        p4.setDescription("24 inch LED");
        p4.setPrice(12000);
        p4.setQuantity(8);
        dao.saveProduct(p4);

        Product p5 = new Product();
        p5.setName("Printer");
        p5.setDescription("Laser Printer");
        p5.setPrice(18000);
        p5.setQuantity(4);
        dao.saveProduct(p5);

        Product p6 = new Product();
        p6.setName("USB Drive");
        p6.setDescription("64GB Pendrive");
        p6.setPrice(800);
        p6.setQuantity(30);
        dao.saveProduct(p6);

        Product p7 = new Product();
        p7.setName("Webcam");
        p7.setDescription("HD Webcam");
        p7.setPrice(3500);
        p7.setQuantity(12);
        dao.saveProduct(p7);

        // UPDATE PRODUCT
        Product update = new Product();
        update.setId(1);
        update.setPrice(63000);
        dao.updateProduct(update);

        // READ PRODUCT BY ID
        Product prod1 = dao.getProductById(1);
        System.out.println("Product ID 1: " + prod1.getName() + " " + prod1.getPrice());

        // READ ALL PRODUCTS
        System.out.println("\nAll Products:");
        List<Product> list = dao.getAllProducts();
        for (Product prod : list) {
            System.out.println(prod.getId() + " " + prod.getName() + " " + prod.getQuantity());
        }

        // SORT BY QUANTITY (HQL)
        System.out.println("\nProducts sorted by quantity (High to Low):");
        List<Product> sortedList = dao.getProductsSortedByQuantity();
        for (Product pr : sortedList) {
            System.out.println(pr.getName() + " " + pr.getQuantity());
        }

        // PAGINATION - FIRST 3
        System.out.println("\nFirst 3 Products:");
        List<Product> first3 = dao.getProductsWithPagination(0, 3);
        for (Product pr1 : first3) {
            System.out.println(pr1.getName());
        }

        // PAGINATION - NEXT 3
        System.out.println("\nNext 3 Products:");
        List<Product> next3 = dao.getProductsWithPagination(3, 3);
        for (Product pr2 : next3) {
            System.out.println(pr2.getName());
        }

        // DELETE PRODUCT
        dao.deleteProduct(2);

        System.out.println("\nProduct CRUD Completed");
    }
}
