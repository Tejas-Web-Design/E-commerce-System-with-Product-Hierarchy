/**
 * 
 */
package com.ecommerce.products;

/**
 * 
 */


public class ClothingProduct extends Product {

    private String size;
    private String color;
    private String material;
    private String gender;

    // Constructor
    public ClothingProduct(String id,
                           String name,
                           double price,
                           String description,
                           int stockQuantity,
                           String size,
                           String color,
                           String material,
                           String gender) {

        super(id, name, price, description, stockQuantity);

        this.size = size;
        this.color = color;
        this.material = material;
        this.gender = gender;
    }

    // Discount Calculation
    @Override
    public double calculateDiscount() {
        return price * 0.15; // 15% Discount
    }

    // Display Product Details
    @Override
    public void displayInfo() {

        System.out.println("\n========== 👕 CLOTHING PRODUCT ==========");

        super.displayInfo();

        System.out.println("Category        : Clothing");
        System.out.println("Size            : " + size);
        System.out.println("Color           : " + color);
        System.out.println("Material        : " + material);
        System.out.println("Gender          : " + gender);

        System.out.println("======================================");
    }

    // Getters

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }

    public String getGender() {
        return gender;
    }

    // Setters

    public void setSize(String size) {
        this.size = size;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
