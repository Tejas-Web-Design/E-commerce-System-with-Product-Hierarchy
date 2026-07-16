/**
 * 
 */
package com.ecommerce.products;

/**
 * 
 */


public class ElectronicsProduct extends Product {

    private String brand;
    private int warrantyMonths;
    private int powerConsumption;

    // Constructor
    public ElectronicsProduct(String id,
                              String name,
                              double price,
                              String description,
                              int stockQuantity,
                              String brand,
                              int warrantyMonths,
                              int powerConsumption) {

        super(id, name, price, description, stockQuantity);

        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
        this.powerConsumption = powerConsumption;
    }

    // Discount Calculation
    @Override
    public double calculateDiscount() {
        return price * 0.10; // 10% Discount
    }

    // Display Product Details
    @Override
    public void displayInfo() {

        System.out.println("\n========== 📱 ELECTRONICS PRODUCT ==========");

        super.displayInfo();

        System.out.println("Category        : Electronics");
        System.out.println("Brand           : " + brand);
        System.out.println("Warranty        : " + warrantyMonths + " Months");
        System.out.println("Power           : " + powerConsumption + " Watts");

        System.out.println("=========================================");
    }

    // Getters

    public String getBrand() {
        return brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public int getPowerConsumption() {
        return powerConsumption;
    }

    // Setters

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public void setPowerConsumption(int powerConsumption) {
        this.powerConsumption = powerConsumption;
    }
}