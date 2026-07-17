<div align="center">

# 🛒 E-Commerce Management System

### A Java Object-Oriented Programming Based Console Application

<img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" />
<img src="https://img.shields.io/badge/OOP-Project-blue?style=for-the-badge" />
<img src="https://img.shields.io/badge/Status-Completed-success?style=for-the-badge" />
<img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge" />

---

### 📚 Java • OOP • Collections • File Handling • Serialization

</div>

---

# 📖 Overview

The **E-Commerce Management System** is a console-based Java application developed using **Object-Oriented Programming (OOP)** principles. It simulates the workflow of an online shopping platform by providing complete product management, customer management, shopping cart, order processing, report generation, and persistent file storage.

The project demonstrates the practical implementation of Java concepts including **Inheritance, Polymorphism, Encapsulation, Abstraction, Collections Framework, Exception Handling, Validation, and Serialization**.

---

# ✨ Features

## 📦 Product Management

- Add Products
- View Products
- Search Products
- Update Stock
- Delete Products
- Product Discount Calculation

### Supported Categories

- 📱 Electronics
- 👕 Clothing
- 📚 Books
- 🥦 Grocery

---

## 👤 Customer Management

- Add Customer
- View Customers
- Search Customer
- Update Customer
- Delete Customer

---

## 🛒 Shopping Cart

- Add Products
- Remove Products
- Update Quantity
- View Cart
- Calculate Total
- Clear Cart

---

## 📦 Order Management

- Place Order
- Generate Invoice
- Search Order
- Cancel Order
- View Orders

---

## 📊 Reports

- Inventory Report
- Sales Report
- Customer Count
- Product Count
- Revenue Summary

---

## 💾 File Handling

Automatic data persistence using Java Serialization.

Data is stored in:

```
products.dat
customers.dat
cart.dat
orders.dat
```

---

# 🏗 Project Architecture

```
               +----------------------+
               |  ECommerceSystem     |
               +----------+-----------+
                          |
      --------------------------------------------
      |          |          |          |          |
      |          |          |          |          |
 Product     Customer    Cart      Orders     Reports
 Manager     Manager    Module      Module     Module
      |          |          |          |
      |          |          |          |
 Validation   FileHandler  Collections
```

---

# 📂 Project Structure

```
E-Commerce-Management-System
│
├── src
│   │
│   ├── com.ecommerce.main
│   │      └── ECommerceSystem.java
│   │
│   ├── com.ecommerce.products
│   │      ├── Product.java
│   │      ├── Electronics.java
│   │      ├── Clothing.java
│   │      ├── Book.java
│   │      ├── Grocery.java
│   │      └── ProductManager.java
│   │
│   ├── com.ecommerce.customer
│   │      ├── Customer.java
│   │      └── CustomerManager.java
│   │
│   ├── com.ecommerce.cart
│   │      ├── CartItem.java
│   │      └── ShoppingCart.java
│   │
│   ├── com.ecommerce.orders
│   │      ├── Order.java
│   │      └── OrderManager.java
│   │
│   ├── com.ecommerce.reports
│   │      └── ReportManager.java
│   │
│   └── com.ecommerce.utils
│          ├── Validation.java
│          └── FileHandler.java
│
├── data
│      ├── products.dat
│      ├── customers.dat
│      ├── cart.dat
│      └── orders.dat
│
├── screenshots
│
├── README.md
│
└── Documentation.docx
```

---

# 🚀 Technologies Used

| Technology | Purpose |
|------------|----------|
| Java 17 | Programming Language |
| Eclipse IDE | Development |
| OOP | Software Design |
| ArrayList | Dynamic Storage |
| HashMap | Fast Searching |
| Java Serialization | File Storage |
| Exception Handling | Error Handling |
| Validation | Input Validation |

---

# 🎯 OOP Concepts Implemented

✅ Classes & Objects

✅ Encapsulation

✅ Inheritance

✅ Polymorphism

✅ Abstraction

✅ Constructors

✅ Method Overriding

✅ Method Overloading

---

# 📦 Product Hierarchy

```
                    Product
                       │
      ┌────────────────┼───────────────┐
      │                │               │
 Electronics       Clothing         Book
      │
   Grocery
```

---

# 🔄 Application Workflow

```
Start

↓

Main Menu

↓

Product Management

↓

Customer Management

↓

Shopping Cart

↓

Order Placement

↓

Invoice Generation

↓

Reports

↓

Save Data (.dat)

↓

Exit
```

---

# 💻 Installation

## Clone Repository

```bash
git clone https://github.com/Tejas-Web-Design/E-commerce-System-with-Product-Hierarchy.git
```

---

## Open Project

Open in Eclipse IDE

or

IntelliJ IDEA

---

## Compile

```
Run ECommerceSystem.java
```

---

## Start Application

Console Menu appears

```
1 Product Management

2 Customer Management

3 Shopping Cart

4 Order Management

5 Reports

6 Exit
```

---

# 🧪 Sample Test Data

## Product

```
Product ID : E101

Name : Laptop

Price : 65000

Stock : 10
```

---

## Customer

```
Customer ID : CUS101

Name : Rahul

Email : rahul@gmail.com

Phone : 9876543210
```

---

# 📷 Screenshots

## Main Menu

<img width="1148" height="307" alt="Screenshot 2026-07-16 183515" src="https://github.com/user-attachments/assets/0b10d89f-610e-43fa-8f44-c494951c7b31" />


---

## Product Management

<img width="450" height="207" alt="Screenshot 2026-07-17 142151" src="https://github.com/user-attachments/assets/64354832-5391-484a-883e-69697fb67f14" />


---

## Customer Management

<img width="405" height="200" alt="Screenshot 2026-07-17 142838" src="https://github.com/user-attachments/assets/011bd9bc-f4c5-49fc-a343-09c2377dd607" />


---

## Shopping Cart

<img width="382" height="193" alt="Screenshot 2026-07-17 143305" src="https://github.com/user-attachments/assets/bfec57df-6c05-4ecd-97a5-2d0bf1932c5f" />


---

## Order Invoice

<img width="457" height="517" alt="Screenshot 2026-07-16 190222" src="https://github.com/user-attachments/assets/ea87d238-c220-4ec6-a613-df9ad263eca7" />


---

# 📈 Features Demonstrated

- Product Hierarchy
- Dynamic Polymorphism
- Runtime Method Dispatch
- Collection Framework
- HashMap Searching
- Serialization
- Exception Handling
- Validation
- Modular Programming

---

# 📋 Documentation

The project includes complete documentation with:

- Project Overview
- UML Class Diagram
- Architecture Diagram
- Package Structure
- Module Explanation
- Workflow
- Screenshots
- Test Cases
- Sample Test Data
- Future Enhancements
- References

---

# 🌟 Future Enhancements

- JavaFX GUI
- MySQL Database
- Spring Boot Backend
- REST APIs
- User Authentication
- Payment Gateway
- Product Images
- Email Notifications
- Mobile Application
- Cloud Deployment
- AI Product Recommendation

---

# 🤝 Contributing

Contributions are welcome.

1. Fork this repository
2. Create a feature branch
3. Commit changes
4. Push to your branch
5. Open a Pull Request

---

# 👩‍💻 Developer

**Tejasri Konidena**

## Java Intern - The Developers Arena

---

# ⭐ If you found this project helpful...

Please consider giving it a **Star ⭐** on GitHub.

---

<div align="center">

## Thank You ❤️

**Happy Coding 🚀**

</div>
