# 📖 User Manual

# E-Commerce Management System

## Version

1.0

---

# Table of Contents

1. Introduction
2. System Requirements
3. Starting the Application
4. Main Menu
5. Product Management
6. Customer Management
7. Shopping Cart
8. Order Management
9. Reports
10. Exit Application

---

# 1. Introduction

The E-Commerce Management System is a Java Console Application developed using Object-Oriented Programming (OOP) concepts.

The application allows users to:

- Manage Products
- Manage Customers
- Manage Shopping Cart
- Place Orders
- Generate Reports
- Store Data Permanently using File Handling

---

# 2. System Requirements

- Java JDK 17 or above
- Eclipse IDE / IntelliJ IDEA / VS Code
- Windows/Linux/macOS

---

# 3. Starting the Application

Run

```
ECommerceSystem.java
```

The following menu appears.

```
=========================================
        E-COMMERCE MANAGEMENT SYSTEM
=========================================
1. Product Management
2. Customer Management
3. Shopping Cart
4. Order Management
5. Reports
6. Exit
```

---

# 4. Product Management

Select

```
1. Product Management
```

Features available:

- Add Product
- View Products
- Search Product
- Update Stock
- Delete Product

Supported Categories

- Electronics
- Clothing
- Books
- Grocery

---

## Add Product

Select

```
1. Add Product
```

Choose Product Category.

Example

```
Electronics

Product ID
Product Name
Price
Description
Stock
Brand
Warranty
Power Consumption
```

The product is stored permanently.

---

## View Products

Displays all available products.

Each product displays

- Product ID
- Name
- Price
- Discount
- Final Price
- Category Details

---

## Search Product

Search products using

- Product ID
- Product Name
- Category
- Price Range

---

## Update Stock

Enter

- Product ID
- New Stock Quantity

Stock is updated immediately.

---

## Delete Product

Enter Product ID.

The selected product will be removed permanently.

---

# 5. Customer Management

Select

```
2. Customer Management
```

Available Features

- Add Customer
- View Customers
- Search Customer
- Update Customer
- Delete Customer

---

## Add Customer

Required Details

- Customer ID
- Name
- Email
- Phone
- Address

Validation is performed before saving.

---

## View Customers

Displays complete customer information.

---

## Search Customer

Search using

- Customer ID
- Customer Name

---

## Update Customer

Modify

- Email
- Phone
- Address

---

## Delete Customer

Deletes customer information permanently.

---

# 6. Shopping Cart

Select

```
3. Shopping Cart
```

Available Features

- Add Product
- View Cart
- Update Quantity
- Remove Product
- Clear Cart

---

## Add Product

Enter

- Product ID
- Quantity

Product is added into shopping cart.

---

## Update Quantity

Modify quantity of an existing product.

---

## Remove Product

Removes selected product from cart.

---

## Clear Cart

Removes all products from shopping cart.

---

# 7. Order Management

Select

```
4. Order Management
```

Available Features

- Place Order
- View Orders
- Search Order
- Cancel Order

---

## Place Order

Requirements

- Customer must exist
- Shopping cart must not be empty

System automatically

- Creates Order ID
- Calculates GST
- Calculates Final Amount
- Generates Invoice

---

## Search Order

Search using

```
Order ID
```

Displays complete invoice.

---

## Cancel Order

Changes order status to

```
Cancelled
```

---

# 8. Reports

Select

```
5. Reports
```

Available Reports

- Inventory Report
- Sales Report
- Low Stock Report
- Customer Report

Reports provide complete business statistics.

---

# 9. Data Storage

Application stores data automatically.

Files generated

```
products.dat
customers.dat
cart.dat
orders.dat
```

No manual saving is required.

---

# 10. Exit

Select

```
6. Exit
```

All data is already saved before application closes.

---

# Notes

- Product IDs should be unique.
- Customer IDs should be unique.
- Invalid input is validated.
- Data remains available after restarting the application.
- Shopping cart is cleared automatically after successful order placement.

---

# End of User Manual