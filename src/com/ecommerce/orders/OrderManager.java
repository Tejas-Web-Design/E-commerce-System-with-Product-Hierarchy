/**
 * 
 */
package com.ecommerce.orders;

/**
 * 
 */


import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import com.ecommerce.utils.FileHandler;

public class OrderManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Order> orders;
    private HashMap<String, Order> orderMap;

    // Constructor

 

    public OrderManager() {

        // Load Orders From File
        orders = FileHandler.loadData("data/orders.dat");

        // Initialize HashMap
        orderMap = new HashMap<>();

        // Rebuild HashMap
        for (Order order : orders) {

            orderMap.put(order.getOrderId(), order);

        }

    }

    // Create Order

    public void addOrder(Order order) {

        orders.add(order);

        orderMap.put(order.getOrderId(), order);
        
     // Save Orders
        FileHandler.saveData("data/orders.dat", orders);

        System.out.println("Order placed successfully.");

    }

    // Display All Orders

    public void displayOrders() {

        if (orders.isEmpty()) {

            System.out.println("📦 No orders available.");

            return;

        }

        System.out.println("\n============= 📦 ALL ORDERS =============");

        for (Order order : orders) {

            order.displayOrder();

        }

    }

    // Search Order

    public Order searchOrder(String orderId) {

        return orderMap.get(orderId);

    }

    // Update Order Status

    public void updateOrderStatus(String orderId,
                                  String status) {

        Order order = orderMap.get(orderId);

        if (order == null) {

            System.out.println("📦 Order not found.");

            return;

        }

        order.setOrderStatus(status);
        
     // Save Orders
        FileHandler.saveData("data/orders.dat", orders);

        System.out.println("📦 Order status updated.");

    }

    // Delete Order

    public void deleteOrder(String orderId) {

        Order order = orderMap.remove(orderId);

        if (order == null) {

            System.out.println("📦 Order not found.");

            return;

        }

        orders.remove(order);
        
     // Save Orders
        FileHandler.saveData("data/orders.dat", orders);

        System.out.println("📦 Order deleted successfully.");

    }

    // Total Orders

    public int getTotalOrders() {

        return orders.size();

    }

    // Total Revenue

    public double getTotalRevenue() {

        double revenue = 0;

        for (Order order : orders) {

            revenue += order.getFinalAmount();

        }

        return revenue;

    }

    // Sales Report

    public void generateSalesReport() {

        System.out.println("\n========== 📋 SALES REPORT ==========");

        System.out.println("Total Orders  : " + getTotalOrders());

        System.out.printf("Total Revenue : ₹%.2f%n",
                getTotalRevenue());

        System.out.println("==================================");

    }

    // Getter

    public ArrayList<Order> getOrders() {

        return orders;

    }

}