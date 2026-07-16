/**
 * 
 */
package com.ecommerce.cart;

/**
 * 
 */


import java.io.Serializable;
import com.ecommerce.products.Product;

public class CartItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private Product product;
    private int quantity;

    // Constructor
    public CartItem(Product product, int quantity) {

        this.product = product;
        this.quantity = quantity;

    }

    // Get Product

    public Product getProduct() {

        return product;

    }

    // Set Product

    public void setProduct(Product product) {

        this.product = product;

    }

    // Get Quantity

    public int getQuantity() {

        return quantity;

    }

    // Set Quantity

    public void setQuantity(int quantity) {

        this.quantity = quantity;

    }

    // Calculate Item Total

    public double getItemTotal() {

        return product.getFinalPrice() * quantity;

    }

    // Display Cart Item

    public void displayCartItem() {

        System.out.printf("%-10s %-25s ₹%-10.2f %-8d ₹%-12.2f%n",

                product.getId(),

                product.getName(),

                product.getFinalPrice(),

                quantity,

                getItemTotal());

    }

}
