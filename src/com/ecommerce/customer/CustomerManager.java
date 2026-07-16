/**
 * 
 */
package com.ecommerce.customer;

/**
 * 
 */

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

import com.ecommerce.utils.FileHandler;
import com.ecommerce.utils.Validation;

public class CustomerManager implements Serializable {

    private static final long serialVersionUID = 1L;
    
    

    private ArrayList<Customer> customers;
    private HashMap<String, Customer> customerMap;

    // Constructor


    public CustomerManager() {

        // Load Customer Data From File
        customers = FileHandler.loadData("data/customers.dat");

        // Initialize HashMap
        customerMap = new HashMap<>();

        // Load HashMap From ArrayList
        for (Customer customer : customers) {

            customerMap.put(customer.getCustomerId(), customer);

        }

    }

    // Add Customer

    public void addCustomer(Customer customer) {

        if (customerMap.containsKey(customer.getCustomerId())) {

            System.out.println("❎ Customer ID already exists.");

            return;

        }
        
        if (!Validation.validateCustomerName(customer.getCustomerName())) {

            System.out.println("Invalid Customer Name");
            return;

        }

        if (!Validation.validateEmail(customer.getEmail())) {

            System.out.println("Invalid Email");
            return;

        }

        if (!Validation.validatePhone(customer.getPhoneNumber())) {

            System.out.println("Invalid Phone Number");
            return;

        }

        if (!Validation.validateAddress(customer.getAddress())) {

            System.out.println("Address Required");
            return;

        }
        customers.add(customer);

        customerMap.put(customer.getCustomerId(), customer);
        
     // Save Customer Data
        FileHandler.saveData("data/customers.dat", customers);

        System.out.println("👤 Customer added successfully.");

    }

    // Display All Customers

    public void displayCustomers() {

        if (customers.isEmpty()) {

            System.out.println("⛔ No customers available.");

            return;

        }

        System.out.println("\n============= 👥 CUSTOMER LIST =============");

        for (Customer customer : customers) {

            customer.displayCustomer();

        }

    }

    // Search by ID

    public Customer searchCustomerById(String customerId) {

        return customerMap.get(customerId);

    }

    // Search by Name

    public void searchCustomerByName(String name) {

        boolean found = false;

        for (Customer customer : customers) {

            if (customer.getCustomerName()
                    .equalsIgnoreCase(name)) {

                customer.displayCustomer();

                found = true;

            }

        }

        if (!found) {

            System.out.println("❓ Customer not found.");

        }

    }

    // Update Customer

    public void updateCustomer(String customerId,
                               String email,
                               String phone,
                               String address) {

        Customer customer = customerMap.get(customerId);

        if (customer == null) {

            System.out.println("❓Customer not found.");

            return;

        }

        customer.setEmail(email);

        customer.setPhoneNumber(phone);

        customer.setAddress(address);
        
     // Save Customer Data
        FileHandler.saveData("data/customers.dat", customers);

        System.out.println("✅ Customer updated successfully.");

    }

    // Delete Customer

    public void deleteCustomer(String customerId) {

        Customer customer = customerMap.remove(customerId);

        if (customer == null) {

            System.out.println("❓Customer not found.");

            return;

        }

        customers.remove(customer);
        
     // Save Customer Data
        FileHandler.saveData("data/customers.dat", customers);

        System.out.println("❌ Customer deleted successfully.");

    }

    // Total Customers

    public int getCustomerCount() {

        return customers.size();

    }

    // Getter

    public ArrayList<Customer> getCustomers() {

        return customers;

    }

}
