/**
 * 
 */
package com.ecommerce.products;

/**
 * 
 */


public class GroceryProduct extends Product {

    private String brand;
    private double weight;
    private String expiryDate;
    private boolean organic;

    // Constructor
    public GroceryProduct(String id,
                          String name,
                          double price,
                          String description,
                          int stockQuantity,
                          String brand,
                          double weight,
                          String expiryDate,
                          boolean organic) {

        super(id, name, price, description, stockQuantity);

        this.brand = brand;
        this.weight = weight;
        this.expiryDate = expiryDate;
        this.organic = organic;
    }

    // Discount Calculation
    @Override
    public double calculateDiscount() {
        return price * 0.08; // 8% Discount
    }

    // Display Product Details
    @Override
    public void displayInfo() {

        System.out.println("\n========== 🥦 GROCERY PRODUCT ==========");

        super.displayInfo();

        System.out.println("Category        : Grocery");
        System.out.println("Brand           : " + brand);
        System.out.println("Weight          : " + weight + " Kg");
        System.out.println("Expiry Date     : " + expiryDate);
        System.out.println("Organic         : " + (organic ? "Yes" : "No"));

        System.out.println("=====================================");
    }

    // Getters

    public String getBrand() {
        return brand;
    }

    public double getWeight() {
        return weight;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public boolean isOrganic() {
        return organic;
    }

    // Setters

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setOrganic(boolean organic) {
        this.organic = organic;
    }
}