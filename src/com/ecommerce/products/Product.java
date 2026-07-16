
package com.ecommerce.products;

/**
 * 
 */


import java.io.Serializable;

public abstract class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String id;
    protected String name;
    protected double price;
    protected String description;
    protected int stockQuantity;

    public Product(String id,
                   String name,
                   double price,
                   String description,
                   int stockQuantity) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stockQuantity = stockQuantity;
    }

    // Abstract Method
    public abstract double calculateDiscount();

    // Concrete Method
    public double getFinalPrice() {
        return price - calculateDiscount();
    }

    // Display Product Information
    public void displayInfo() {

        System.out.println("----------------------------------------");
        System.out.println("Product ID      : " + id);
        System.out.println("Product Name    : " + name);
        System.out.println("Price           : ₹" + price);
        System.out.println("Description     : " + description);
        System.out.println("Stock Available : " + stockQuantity);
        System.out.println("Discount        : ₹" + calculateDiscount());
        System.out.println("Final Price     : ₹" + getFinalPrice());
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}