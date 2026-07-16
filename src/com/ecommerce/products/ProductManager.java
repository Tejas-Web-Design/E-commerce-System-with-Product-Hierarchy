/**
 * 
 */
package com.ecommerce.products;

/**
 * 
 */


import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import com.ecommerce.utils.FileHandler;
import com.ecommerce.utils.Validation;

import java.util.Collections;
import java.util.Comparator;

public class ProductManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Product> products;
    private HashMap<String, Product> productMap;

    // Constructor

    public ProductManager() {

        products = FileHandler.loadData("data/products.dat");

        productMap = new HashMap<>();

        for(Product product : products){

            productMap.put(product.getId(), product);

        }

    }

    // Add Product

    public void addProduct(Product product) {

        if(productMap.containsKey(product.getId())) {

            System.out.println("Product ID already exists.");

            return;

        }
        if (!Validation.validateProductId(product.getId())) {

            System.out.println("Invalid Product ID");
            return;

        }

        if (!Validation.validateProductName(product.getName())) {

            System.out.println("Invalid Product Name");
            return;

        }

        if (!Validation.validatePrice(product.getPrice())) {

            System.out.println("Invalid Price");
            return;

        }

        if (!Validation.validateStock(product.getStockQuantity())) {

            System.out.println("Invalid Stock");
            return;

        }

        // If all validations pass
        products.add(product);
      

        productMap.put(product.getId(), product);
        
        FileHandler.saveData("data/products.dat", products);

        System.out.println(product.getName() + " added successfully.");

    }

    // Display All Products

    public void displayProducts() {

        if(products.isEmpty()) {

            System.out.println("No products available.");

            return;

        }

        for(Product product : products) {

            product.displayInfo();

        }

    }

    // Search Product by ID

    public Product searchProduct(String productId) {

        return productMap.get(productId);

    }
    
 // Search Product by Name

    public void searchByName(String name) {

        boolean found = false;

        for(Product product : products) {

            if(product.getName().equalsIgnoreCase(name)) {

                product.displayInfo();

                found = true;

            }

        }

        if(!found) {

            System.out.println("Product not found.");

        }

    }
    
 // Search by Category

    public void searchByCategory(String category) {

        boolean found = false;

        System.out.println("\n========== " + category.toUpperCase() + " PRODUCTS ==========");

        for(Product product : products) {

            if(product.getClass().getSimpleName()
                    .toLowerCase()
                    .contains(category.toLowerCase())) {

                product.displayInfo();

                found = true;

            }

        }

        if(!found) {

            System.out.println("No products found.");

        }

    }
    
 // Search by Price Range

    public void searchByPrice(double minPrice,
                              double maxPrice) {

        boolean found = false;

        for(Product product : products) {

            if(product.getFinalPrice() >= minPrice &&
               product.getFinalPrice() <= maxPrice) {

                product.displayInfo();

                found = true;

            }

        }

        if(!found) {

            System.out.println("No products found.");

        }

    }

    // Delete Product

    public void deleteProduct(String productId) {

        Product product = productMap.remove(productId);

        if(product == null) {

            System.out.println("Product not found.");

            return;

        }

        products.remove(product);
        
        FileHandler.saveData("data/products.dat", products);

        System.out.println("Product deleted successfully.");

    }

    // Update Stock

    public void updateStock(String productId, int quantity) {

        Product product = productMap.get(productId);

        if(product == null) {

            System.out.println("Product not found.");

            return;

        }

        product.setStockQuantity(quantity);
        
        FileHandler.saveData("data/products.dat", products);

        System.out.println("Stock updated successfully.");

    }

 // Sort by Name

    public void sortByName() {

        Collections.sort(products,
                Comparator.comparing(Product::getName));

        System.out.println("Products sorted by name.");

    }
    
 // Sort by Price Ascending

    public void sortByPriceAscending() {

        Collections.sort(products,
                Comparator.comparingDouble(Product::getFinalPrice));

        System.out.println("Products sorted by price.");

    }
    
 // Sort by Price Descending

    public void sortByPriceDescending() {

        Collections.sort(products,
                Comparator.comparingDouble(Product::getFinalPrice)
                .reversed());

        System.out.println("Products sorted by price (Descending).");

    }
    
 // Low Stock Report

    public void lowStockReport() {

        System.out.println("\n========== LOW STOCK PRODUCTS ==========");

        boolean found = false;

        for(Product product : products) {

            if(product.getStockQuantity() <= 10) {

                product.displayInfo();

                found = true;

            }

        }

        if(!found) {

            System.out.println("No low stock products.");

        }

    }
    
    
    // Total Products

    public int getTotalProducts() {

        return products.size();

    }

    // Get Product List

    public ArrayList<Product> getProducts() {

        return products;

    }
    
 // Inventory Report

    public void inventoryReport() {

        double totalValue = 0;

        int totalStock = 0;

        for(Product product : products) {

            totalStock += product.getStockQuantity();

            totalValue += product.getFinalPrice()
                    * product.getStockQuantity();

        }

        System.out.println("\n========== INVENTORY REPORT ==========");

        System.out.println("Total Products : " + products.size());

        System.out.println("Total Stock : " + totalStock);

        System.out.printf("Inventory Value : ₹%.2f%n",
                totalValue);

    }

}