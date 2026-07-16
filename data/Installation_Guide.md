# ⚙️ Installation Guide

# E-Commerce Management System

---

# Overview

This guide explains how to install and run the E-Commerce Management System.

---

# Software Requirements

## Operating System

- Windows 10 / 11
- Linux
- macOS

---

## Java

Install

Java Development Kit (JDK)

Recommended Version

```
Java JDK 17
```

or above.

Verify Installation

```
java -version
```

Example

```
java version "17"
```

---

# IDE

Any Java IDE can be used.

Recommended

- Eclipse IDE
- IntelliJ IDEA
- Visual Studio Code

---

# Clone Project

Using Git

```
git clone https://github.com/Tejas-Web-Design/ECommerce-System.git
```

or download ZIP.

---

# Import Project

## Eclipse

File

↓

Import

↓

Existing Java Project

↓

Select Project Folder

↓

Finish

---

## IntelliJ IDEA

Open

↓

Select Project Folder

↓

Open

---

# Project Structure

```
ECommerce-System
│
├── src
│
│   └── com
│       └── ecommerce
│
│           ├── cart
│           ├── customer
│           ├── orders
│           ├── products
│           ├── reports
│           ├── utils
│           └── main
│
├── data
│
│   ├── products.dat
│   ├── customers.dat
│   ├── cart.dat
│   └── orders.dat
│
├── docs
│
└── README.md
```

---

# Build Project

Compile all Java files.

In Eclipse

```
Project

↓

Build Automatically
```

should be enabled.

---

# Run Application

Run

```
ECommerceSystem.java
```

located inside

```
src/com/ecommerce/main
```

---

# Application Starts

Main Menu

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

# Data Files

The application automatically creates

```
data/
```

folder.

Files generated

```
products.dat
customers.dat
cart.dat
orders.dat
```

These files store application data permanently.

---

# Troubleshooting

## Problem

```
Product not found
```

Solution

Add products before searching.

---

## Problem

```
Customer not found
```

Solution

Create customer before placing order.

---

## Problem

```
Shopping Cart is Empty
```

Solution

Add products into shopping cart.

---

## Problem

```
NullPointerException
```

Solution

Delete old

```
orders.dat
```

file after changing serialized classes.

---

## Problem

```
Compilation Errors
```

Solution

- Clean Project
- Build Project
- Run Again

---

# Recommended Java Version

```
JDK 17
```

---

# Recommended IDE

- Eclipse IDE
- IntelliJ IDEA

---

# Support

If any issue occurs

1. Clean Project
2. Refresh Project
3. Delete old `.dat` files if class structure changes
4. Rebuild project
5. Run again

---

# Installation Complete

The E-Commerce Management System is now ready to use.