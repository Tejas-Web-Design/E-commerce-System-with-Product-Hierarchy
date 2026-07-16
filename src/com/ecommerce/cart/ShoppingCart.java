/**
 * 
 */
package com.ecommerce.cart;

/**
 * 
 */


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.products.Product;
import com.ecommerce.utils.FileHandler;
import com.ecommerce.utils.Validation;

public class ShoppingCart implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<CartItem> cartItems;
    private double totalAmount;

    // Constructor
 

    public ShoppingCart() {

        // Load Cart Items From File
        cartItems = FileHandler.loadData("data/cart.dat");

        // If File Doesn't Exist
        if (cartItems == null) {

            cartItems = new ArrayList<>();

        }

        // Calculate Total Amount
        calculateTotal();

    }

    // Add Product to Cart
    public void addProduct(Product product, int quantity) {

        for (CartItem item : cartItems) {

            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {

                item.setQuantity(item.getQuantity() + quantity);

                calculateTotal();

                System.out.println(product.getName() + " quantity updated in cart.🛒");

                return;
            }
        }
        
        if (!Validation.validateQuantity(quantity)) {

            System.out.println("Invalid Quantity");
            return;

        }

        cartItems.add(new CartItem(product, quantity));

        calculateTotal();
        
        FileHandler.saveData("data/cart.dat", cartItems);
        System.out.println(product.getName() + " added to cart successfully.");

    }

    // Remove Product
    public void removeProduct(String productId) {

        boolean removed = cartItems.removeIf(item ->
                item.getProduct().getId().equalsIgnoreCase(productId));

        if (removed) {

            calculateTotal();

            System.out.println("Product removed successfully.");

        } else {

            System.out.println("Product not found in cart.");

        }

    }

    // Update Quantity
    public void updateQuantity(String productId, int quantity) {

        for (CartItem item : cartItems) {

            if (item.getProduct().getId().equalsIgnoreCase(productId)) {

                item.setQuantity(quantity);

                calculateTotal();
                
                FileHandler.saveData("data/cart.dat", cartItems);

                System.out.println("Quantity updated successfully.");

                return;
            }

        }

        System.out.println("Product not found.");

    }

    // Clear Cart
    public void clearCart() {

        cartItems.clear();

        totalAmount = 0;
        
        FileHandler.saveData("data/cart.dat", cartItems);

        System.out.println("🛒 Shopping cart cleared.");

    }

    // Calculate Total Amount
    public void calculateTotal() {

        totalAmount = 0;

        for (CartItem item : cartItems) {

            totalAmount += item.getItemTotal();

        }

    }

    // Display Shopping Cart
    public void displayCart() {

        System.out.println("\n================ 🛒 SHOPPING CART ================");

        if (cartItems.isEmpty()) {

            System.out.println("Your cart is empty 🛒.");

            return;

        }

        System.out.printf("%-10s %-25s %-12s %-10s %-12s%n",
                "ID",
                "Product",
                "Price",
                "Qty",
                "Total");

        System.out.println("-----------------------------------------------------------------------");

        for (CartItem item : cartItems) {

            item.displayCartItem();

        }

        System.out.println("-----------------------------------------------------------------------");

        System.out.printf("Total Amount : ₹%.2f%n", totalAmount);

    }

    // Search Product in Cart
    public CartItem searchProduct(String productId) {

        for (CartItem item : cartItems) {

            if (item.getProduct().getId().equalsIgnoreCase(productId)) {

                return item;

            }

        }

        return null;

    }

    // Total Products
    public int getTotalProducts() {

        return cartItems.size();

    }

    // Cart Empty?
    public boolean isCartEmpty() {

        return cartItems.isEmpty();

    }

    // Getter

    public List<CartItem> getCartItems() {

        return cartItems;

    }

    public double getTotalAmount() {

        return totalAmount;

    }

}