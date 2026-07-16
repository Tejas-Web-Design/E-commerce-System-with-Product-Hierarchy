/**
 * 
 */
package com.ecommerce.utils;

/**
 * 
 */

public class Validation {

    // Validate Product ID

    public static boolean validateProductId(String id) {

        return id != null &&
               !id.trim().isEmpty();

    }

    // Validate Product Name

    public static boolean validateProductName(String name) {

        return name != null &&
               !name.trim().isEmpty();

    }

    // Validate Price

    public static boolean validatePrice(double price) {

        return price > 0;

    }

    // Validate Stock

    public static boolean validateStock(int stock) {

        return stock >= 0;

    }

    // Validate Quantity

    public static boolean validateQuantity(int quantity) {

        return quantity > 0;

    }

    // Validate Customer Name

    public static boolean validateCustomerName(String name) {

        return name != null &&
               !name.trim().isEmpty();

    }

    // Validate Email

    public static boolean validateEmail(String email) {

        return email != null &&
               email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    }

    // Validate Phone Number

    public static boolean validatePhone(String phone) {

        return phone != null &&
               phone.matches("\\d{10}");

    }

    // Validate Address

    public static boolean validateAddress(String address) {

        return address != null &&
               !address.trim().isEmpty();

    }

}