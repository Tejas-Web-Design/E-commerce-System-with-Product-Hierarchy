/**
 * 
 */
package com.ecommerce.orders;

/**
 * 
 */


import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import com.ecommerce.cart.CartItem;
import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.customer.Customer;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    private static int orderCounter = 1000;

    private String orderId;
    private Customer customer;
    private ArrayList<CartItem> orderedItems;
    private Date orderDate;
    private double subTotal;
    private double gst;
    private double finalAmount;
    private String orderStatus;

    // Constructor

    public Order(Customer customer, ShoppingCart shoppingCart) {

        this.orderId = "ORD" + orderCounter++;

        this.customer = customer;

        orderedItems = new ArrayList<>();

        for (CartItem item : shoppingCart.getCartItems()) {

            orderedItems.add(
                    new CartItem(
                            item.getProduct(),
                            item.getQuantity()));

        }

        this.orderDate = new Date();

        this.orderStatus = "Processing";

        calculateBill();

    }

    // Calculate Bill

    private void calculateBill() {

    	subTotal = 0;

    	for (CartItem item : orderedItems) {

    	    subTotal += item.getItemTotal();

    	}

        gst = subTotal * 0.18;

        finalAmount = subTotal + gst;

    }

    // Display Invoice

    public void displayOrder() {

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        System.out.println("\n==============================================");
        System.out.println("            📦  ORDER INVOICE");
        System.out.println("==============================================");

        System.out.println("Order ID      : " + orderId);
        System.out.println("Order Date    : " + sdf.format(orderDate));
        System.out.println("Status        : " + orderStatus);

        System.out.println();

        customer.displayCustomer();

        System.out.println("\n================ ORDER ITEMS ================");

        System.out.printf("%-10s %-25s %-12s %-10s %-12s%n",
                "ID",
                "Product",
                "Price",
                "Qty",
                "Total");

        System.out.println("-----------------------------------------------------------------------");

        for (CartItem item : orderedItems) {

            item.displayCartItem();

        }

        System.out.println("-----------------------------------------------------------------------");

        System.out.println("\n-------------- 📜 BILL SUMMARY ----------------");

        System.out.printf("Subtotal      : ₹%.2f%n", subTotal);

        System.out.printf("GST (18%%)     : ₹%.2f%n", gst);

        System.out.printf("Final Amount  : ₹%.2f%n", finalAmount);

        System.out.println("--------------------------------------------");

        System.out.println("🎉 Thank You For Shopping With Us! 🎉");

        System.out.println("==============================================");

    }

    // Getters

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<CartItem> getOrderedItems() {
        return orderedItems;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public double getGST() {
        return gst;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    // Setter

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

}