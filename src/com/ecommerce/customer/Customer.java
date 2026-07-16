/**
 * 
 */
package com.ecommerce.customer;

/**
 * 
 */


import java.io.Serializable;

public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String customerId;
    private String customerName;
    private String email;
    private String phoneNumber;
    private String address;

    // Constructor

    public Customer(String customerId,
                    String customerName,
                    String email,
                    String phoneNumber,
                    String address) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;

    }

    // Getters

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    // Setters

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Display Customer Details

    public void displayCustomer() {

        System.out.println("\n========== 👤 CUSTOMER DETAILS ==========");

        System.out.println("Customer ID   : " + customerId);
        System.out.println("Name          : " + customerName);
        System.out.println("Email         : " + email);
        System.out.println("Phone         : " + phoneNumber);
        System.out.println("Address       : " + address);

        System.out.println("======================================");

    }

    @Override
    public String toString() {

        return customerId + " | " +
               customerName + " | " +
               email + " | " +
               phoneNumber + " | " +
               address;

    }

}