package com.example.product;

public class MainApp {

 public static void main(String[] args) {

  ProductDAO dao = new ProductDAO();

  // Insert Products
  Product p1 = new Product("Laptop","Dell Laptop",50000,10);
  Product p2 = new Product("Mouse","Wireless Mouse",500,50);

  dao.addProduct(p1);
  dao.addProduct(p2);

  // Retrieve Product
  Product p = dao.getProduct(1);
  System.out.println("Product Name: " + p.getName());
  System.out.println("Price: " + p.getPrice());

  // Update Product
  dao.updateProduct(1,55000,8);

  // Delete Product
  dao.deleteProduct(2);

  System.out.println("CRUD Operations Completed");
 }
}