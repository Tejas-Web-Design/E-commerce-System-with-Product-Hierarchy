/**
 * 
 */
package com.ecommerce.main;

/**
 * 
 */


import java.util.Scanner;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.customer.Customer;
import com.ecommerce.customer.CustomerManager;
import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderManager;
import com.ecommerce.products.BookProduct;
import com.ecommerce.products.ClothingProduct;
import com.ecommerce.products.ElectronicsProduct;
import com.ecommerce.products.GroceryProduct;
import com.ecommerce.products.Product;
import com.ecommerce.products.ProductManager;


public class ECommerceSystem {

    private static Scanner scanner = new Scanner(System.in);

    private static ProductManager productManager =
            new ProductManager();

    private static CustomerManager customerManager =
            new CustomerManager();

    private static OrderManager orderManager =
            new OrderManager();

    private static ShoppingCart shoppingCart =
            new ShoppingCart();
    
    
    public static void main(String[] args) {

        boolean exit = false;

        while (!exit) {

            showMainMenu();

            int choice = getChoice();

            switch (choice) {

            case 1:

                productMenu();

                break;

            case 2:

                customerMenu();

                break;

            case 3:

                cartMenu();

                break;

            case 4:

                orderMenu();

                break;

            case 5:

                reportsMenu();

                break;

            case 6:

                System.out.println("\n 🎉Thank You For Using E-Commerce System.🎉");

                exit = true;

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

        scanner.close();

    }
    
    
    private static void showMainMenu() {

        System.out.println();

        System.out.println("==========================================");
        System.out.println("        E-COMMERCE MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        System.out.println("1. Product Management");

        System.out.println("2. Customer Management");

        System.out.println("3. Shopping Cart");

        System.out.println("4. Order Management");

        System.out.println("5. Reports");

        System.out.println("6. Exit");

        System.out.print("\nEnter Choice : ");

    }
    
    private static int getChoice() {

        try {

            return Integer.parseInt(scanner.nextLine());

        }

        catch (Exception e) {

            return -1;

        }

    }
    
    private static void productMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n====================================");
            System.out.println("        PRODUCT MANAGEMENT");
            System.out.println("====================================");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Product");
            System.out.println("6. Back");

            System.out.print("\nEnter Choice : ");

            int choice = getChoice();

            switch (choice) {

            case 1:

                addProduct();

                break;

            case 2:

                productManager.displayProducts();

                break;

            case 3:

                searchProduct();

                break;

            case 4:

                updateStock();

                break;

            case 5:

                deleteProduct();

                break;

            case 6:

                back = true;

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

    }

    private static void customerMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n====================================");
            System.out.println("      CUSTOMER MANAGEMENT");
            System.out.println("====================================");

            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Back");

            System.out.print("\nEnter Choice : ");

            int choice = getChoice();

            switch (choice) {

            case 1:
                addCustomer();
                break;

            case 2:
                customerManager.displayCustomers();
                break;

            case 3:
                searchCustomer();
                break;

            case 4:
                updateCustomer();
                break;

            case 5:
                deleteCustomer();
                break;

            case 6:
                back = true;
                break;

            default:
                System.out.println("Invalid Choice.");
            }

        }

    }

 // Shopping Cart Menu

    private static void cartMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n====================================");
            System.out.println("         SHOPPING CART");
            System.out.println("====================================");

            System.out.println("1. Add Product To Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Update Quantity");
            System.out.println("4. Remove Product");
            System.out.println("5. Clear Cart");
            System.out.println("6. Back");

            System.out.print("\nEnter Choice : ");

            int choice = getChoice();

            switch (choice) {

            case 1:

                // Add Product into Shopping Cart
                addToCart();

                break;

            case 2:

                // Display all products available in cart
                shoppingCart.displayCart();

                break;

            case 3:

                // Update quantity of existing product
                updateCartQuantity();

                break;

            case 4:

                // Remove a product from cart
                removeFromCart();

                break;

            case 5:

                // Remove all products from cart
                clearCart();

                break;

            case 6:

                // Return to Main Menu
                back = true;

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

    }

    
 // Order Management Menu

    private static void orderMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n====================================");
            System.out.println("        ORDER MANAGEMENT");
            System.out.println("====================================");

            System.out.println("1. Place Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Search Order");
            System.out.println("4. Cancel Order");
            System.out.println("5. Back");

            System.out.print("\nEnter Choice : ");

            int choice = getChoice();

            switch (choice) {

            case 1:

                // Place New Order
                placeOrder();

                break;

            case 2:

                // Display All Orders
                orderManager.displayOrders();

                break;

            case 3:

                // Search Existing Order
                searchOrder();

                break;

            case 4:

                // Cancel Existing Order
                cancelOrder();

                break;

            case 5:

                // Return To Main Menu
                back = true;

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

    }

 // Reports Menu

    private static void reportsMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n====================================");
            System.out.println("            REPORTS");
            System.out.println("====================================");

            System.out.println("1. Inventory Report");
            System.out.println("2. Low Stock Report");
            System.out.println("3. Customer Report");
            System.out.println("4. Sales Report");
            System.out.println("5. Revenue Report");
            System.out.println("6. Back");

            System.out.print("\nEnter Choice : ");

            int choice = getChoice();

            switch (choice) {

            case 1:

                inventoryReport();

                break;

            case 2:

                lowStockReport();

                break;

            case 3:

                customerReport();

                break;

            case 4:

                salesReport();

                break;

            case 5:

                revenueReport();

                break;

            case 6:

                back = true;

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

    }
    
    // Product Management
    
    private static void addProduct() {

        System.out.println("\n========== ADD PRODUCT ==========");

        System.out.println("1. 📱 Electronics");
        System.out.println("2. 👕 Clothing");
        System.out.println("3. 📚 Books");
        System.out.println("4. 🥦 Grocery");

        System.out.print("Choose Product Type : ");

        int type = getChoice();

        System.out.print("Product ID : ");
        String id = scanner.nextLine();

        System.out.print("Product Name : ");
        String name = scanner.nextLine();

        System.out.print("Price : ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Description : ");
        String description = scanner.nextLine();

        System.out.print("Stock Quantity : ");
        int stock = Integer.parseInt(scanner.nextLine());

        switch(type) {

        case 1:

            System.out.print("Brand : ");
            String brand = scanner.nextLine();

            System.out.print("Warranty (Months) : ");
            int warranty = Integer.parseInt(scanner.nextLine());

            System.out.print("Power Consumption (Watts) : ");
            int power = Integer.parseInt(scanner.nextLine());

            ElectronicsProduct electronics =
                    new ElectronicsProduct(
                            id,
                            name,
                            price,
                            description,
                            stock,
                            brand,
                            warranty,
                            power);

            productManager.addProduct(electronics);

            break;
            
        case 2:

            System.out.print("Size : ");
            String size = scanner.nextLine();

            System.out.print("Color : ");
            String color = scanner.nextLine();

            System.out.print("Material : ");
            String material = scanner.nextLine();

            System.out.print("Gender : ");
            String gender = scanner.nextLine();

            ClothingProduct clothing =
                    new ClothingProduct(
                            id,
                            name,
                            price,
                            description,
                            stock,
                            size,
                            color,
                            material,
                            gender);

            productManager.addProduct(clothing);

            break;
            
        case 3:

            System.out.print("Author : ");
            String author = scanner.nextLine();

            System.out.print("ISBN : ");
            String isbn = scanner.nextLine();

            System.out.print("Publisher : ");
            String publisher = scanner.nextLine();

            System.out.print("Number of Pages : ");
            int pages = Integer.parseInt(scanner.nextLine());

            BookProduct book =
                    new BookProduct(
                            id,
                            name,
                            price,
                            description,
                            stock,
                            author,
                            isbn,
                            publisher,
                            pages);

            productManager.addProduct(book);

            break;
            
        case 4:

            System.out.print("Brand : ");
            String groceryBrand = scanner.nextLine();

            System.out.print("Weight (Kg) : ");
            double weight = Double.parseDouble(scanner.nextLine());

            System.out.print("Expiry Date : ");
            String expiryDate = scanner.nextLine();

            System.out.print("Organic (true/false) : ");
            boolean organic = Boolean.parseBoolean(scanner.nextLine());

            GroceryProduct grocery =
                    new GroceryProduct(
                            id,
                            name,
                            price,
                            description,
                            stock,
                            groceryBrand,
                            weight,
                            expiryDate,
                            organic);

            productManager.addProduct(grocery);

            break;
            
        default:

            System.out.println("Invalid Product Type.");
            
        }
    }
    private static void searchProduct() {

        System.out.println("\n========== SEARCH PRODUCT ==========");

        System.out.println("1. Search By ID");
        System.out.println("2. Search By Name");
        System.out.println("3. Search By Category");
        System.out.println("4. Search By Price Range");
        System.out.println("5. Back");

        System.out.print("\nEnter Choice : ");

        int choice = getChoice();

        switch(choice) {

        case 1:

            System.out.print("Enter Product ID : ");

            String id = scanner.nextLine();

            if(productManager.searchProduct(id) != null) {

                productManager.searchProduct(id).displayInfo();

            }

            else {

                System.out.println("Product not found.");

            }

            break;

        case 2:

            System.out.print("Enter Product Name : ");

            String name = scanner.nextLine();

            productManager.searchByName(name);

            break;

        case 3:

            System.out.println("\nCategories");
            System.out.println("Electronics");
            System.out.println("Clothing");
            System.out.println("Book");
            System.out.println("Grocery");

            System.out.print("\nEnter Category : ");

            String category = scanner.nextLine();

            productManager.searchByCategory(category);

            break;

        case 4:

            System.out.print("Minimum Price : ");

            double min = Double.parseDouble(scanner.nextLine());

            System.out.print("Maximum Price : ");

            double max = Double.parseDouble(scanner.nextLine());

            productManager.searchByPrice(min, max);

            break;

        case 5:

            return;

        default:

            System.out.println("Invalid Choice.");

        }

    }

    private static void updateStock() {

        System.out.println("\n========== UPDATE STOCK ==========");

        System.out.print("Enter Product ID : ");

        String id = scanner.nextLine();

        System.out.print("Enter New Stock : ");

        int stock = Integer.parseInt(scanner.nextLine());

        productManager.updateStock(id, stock);

    }

    private static void deleteProduct() {

        System.out.println("\n========== DELETE PRODUCT ==========");

        System.out.print("Enter Product ID : ");

        String id = scanner.nextLine();

        productManager.deleteProduct(id);

    }
    
    
    
    // Customer Manager 
    
    private static void addCustomer() {

        System.out.println("\n========== ADD CUSTOMER ==========");

        System.out.print("Customer ID : ");
        String id = scanner.nextLine();

        System.out.print("Customer Name : ");
        String name = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Phone Number : ");
        String phone = scanner.nextLine();

        System.out.print("Address : ");
        String address = scanner.nextLine();

        Customer customer = new Customer(
                id,
                name,
                email,
                phone,
                address);

        customerManager.addCustomer(customer);

    }

    private static void searchCustomer() {

        System.out.println("\n========== SEARCH CUSTOMER ==========");

        System.out.println("1. Search By ID");
        System.out.println("2. Search By Name");
        System.out.println("3. Back");

        System.out.print("\nEnter Choice : ");

        int choice = getChoice();

        switch (choice) {

        case 1:

            System.out.print("Enter Customer ID : ");

            String id = scanner.nextLine();

            Customer customer =
                    customerManager.searchCustomerById(id);

            if (customer != null) {

                customer.displayCustomer();

            } else {

                System.out.println("Customer not found.");

            }

            break;

        case 2:

            System.out.print("Enter Customer Name : ");

            String name = scanner.nextLine();

            customerManager.searchCustomerByName(name);

            break;

        case 3:

            return;

        default:

            System.out.println("Invalid Choice.");

        }

    }

    private static void updateCustomer() {

        System.out.println("\n========== UPDATE CUSTOMER ==========");

        System.out.print("Customer ID : ");
        String id = scanner.nextLine();

        System.out.print("New Email : ");
        String email = scanner.nextLine();

        System.out.print("New Phone : ");
        String phone = scanner.nextLine();

        System.out.print("New Address : ");
        String address = scanner.nextLine();

        customerManager.updateCustomer(
                id,
                email,
                phone,
                address);

    }

    private static void deleteCustomer() {

        System.out.println("\n========== DELETE CUSTOMER ==========");

        System.out.print("Customer ID : ");

        String id = scanner.nextLine();

        customerManager.deleteCustomer(id);

    }
    
    
 // Add Product To Shopping Cart

    private static void addToCart() {

        System.out.println("\n========== ADD PRODUCT TO CART ==========");

        // Display Available Products
        productManager.displayProducts();

        // Read Product ID
        System.out.print("\nEnter Product ID : ");
        String productId = scanner.nextLine();

        // Search Product
        Product product = productManager.searchProduct(productId);

        if (product == null) {

            System.out.println("❌ Product not found.");

            return;

        }

        // Read Quantity
        System.out.print("Enter Quantity : ");

        int quantity = Integer.parseInt(scanner.nextLine());

        // Check Stock
        if (quantity > product.getStockQuantity()) {

            System.out.println("❌ Requested quantity exceeds available stock.");

            return;

        }

        // Add Product To Cart
        shoppingCart.addProduct(product, quantity);

    }
    
 // Update Cart Quantity

    private static void updateCartQuantity() {

        System.out.println("\n========== UPDATE CART ==========");

        System.out.print("Enter Product ID : ");

        String productId = scanner.nextLine();

        System.out.print("Enter New Quantity : ");

        int quantity = Integer.parseInt(scanner.nextLine());

        shoppingCart.updateQuantity(productId, quantity);

    }
    
    
 // Remove Product From Cart

    private static void removeFromCart() {

        System.out.println("\n========== REMOVE PRODUCT ==========");

        System.out.print("Enter Product ID : ");

        String productId = scanner.nextLine();

        shoppingCart.removeProduct(productId);

    }

 // Clear Shopping Cart

    private static void clearCart() {

        System.out.print("Are you sure? (Y/N) : ");

        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("Y")) {

            shoppingCart.clearCart();

        } else {

            System.out.println("Operation Cancelled.");

        }

    }
    
    
 // Place Customer Order

    private static void placeOrder() {

        // Check Customer Availability

        if (customerManager.getCustomerCount() == 0) {

            System.out.println("No customers available.");

            return;

        }

        // Check Cart

        if (shoppingCart.isCartEmpty()) {

            System.out.println("Shopping Cart is empty.");

            return;

        }

        System.out.println("\n========== PLACE ORDER ==========");

        System.out.print("Enter Customer ID : ");

        String customerId = scanner.nextLine();

        Customer customer =
                customerManager.searchCustomerById(customerId);

        if (customer == null) {

            System.out.println("Customer not found.");

            return;

        }

        // Create Order

        Order order =
                new Order(customer, shoppingCart);

        orderManager.addOrder(order);

        System.out.println("\n🎉 Order Placed Successfully.");

        System.out.println("Order ID : " + order.getOrderId());

        // Display Invoice

        order.displayOrder();

        // Empty Cart

        shoppingCart.clearCart();

    }
    
    
 // Search Order

    private static void searchOrder() {

        System.out.print("Enter Order ID : ");

        String orderId = scanner.nextLine();

        Order order =
                orderManager.searchOrder(orderId);

        if (order == null) {

            System.out.println("Order not found.");

            return;

        }

        order.displayOrder();

    }

 // Cancel Order

    private static void cancelOrder() {

        System.out.print("Enter Order ID : ");

        String orderId = scanner.nextLine();

        Order order =
                orderManager.searchOrder(orderId);

        if (order == null) {

            System.out.println("Order not found.");

            return;

        }

        order.setOrderStatus("Cancelled");

        orderManager.updateOrderStatus(orderId,
                                       "Cancelled");

        System.out.println("✅ Order Cancelled Successfully.");

    }
    
    
 // Inventory Report

    private static void inventoryReport() {

        productManager.inventoryReport();

    }
    
 // Low Stock Report

    private static void lowStockReport() {

        productManager.lowStockReport();

    }
    
 // Customer Report

    private static void customerReport() {

        System.out.println("\n========== CUSTOMER REPORT ==========");

        System.out.println("Total Customers : "
                + customerManager.getCustomerCount());

        customerManager.displayCustomers();

    }
    
 // Sales Report

    private static void salesReport() {

        orderManager.generateSalesReport();

    }
    
 // Revenue Report

    private static void revenueReport() {

        System.out.println("\n========== REVENUE REPORT ==========");

        System.out.printf("Total Revenue : ₹%.2f%n",
                orderManager.getTotalRevenue());

        System.out.println("===================================");

    }
}