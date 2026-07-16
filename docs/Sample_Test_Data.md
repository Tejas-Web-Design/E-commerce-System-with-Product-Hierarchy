# Sample Test Data

# E-Commerce Management System

This document contains sample data used for testing all modules of the application.

---

# 1. Products

## Electronics

| Field | Value |
|-------|-------|
| Product ID | E101 |
| Product Name | Laptop |
| Price | 65000 |
| Description | Dell Inspiron Laptop |
| Stock | 10 |
| Brand | Dell |
| Warranty | 24 Months |
| Power | 65 Watts |

---

## Electronics

| Field | Value |
|-------|-------|
| Product ID | E102 |
| Product Name | Smartphone |
| Price | 30000 |
| Description | Samsung Galaxy S25 |
| Stock | 25 |
| Brand | Samsung |
| Warranty | 12 Months |
| Power | 25 Watts |

---

## Clothing

| Field | Value |
|-------|-------|
| Product ID | C101 |
| Product Name | T-Shirt |
| Price | 999 |
| Description | Cotton T-Shirt |
| Stock | 50 |
| Size | M |
| Color | Blue |
| Material | Cotton |
| Gender | Men |

---

## Clothing

| Field | Value |
|-------|-------|
| Product ID | C102 |
| Product Name | Jeans |
| Price | 1999 |
| Description | Slim Fit Jeans |
| Stock | 30 |
| Size | 32 |
| Color | Black |
| Material | Denim |
| Gender | Men |

---

## Book

| Field | Value |
|-------|-------|
| Product ID | B101 |
| Product Name | Java Programming |
| Price | 750 |
| Description | Complete Java Guide |
| Stock | 20 |
| Author | James Gosling |
| ISBN | 9781234567890 |
| Publisher | Oracle Press |
| Pages | 550 |

---

## Book

| Field | Value |
|-------|-------|
| Product ID | B102 |
| Product Name | Data Structures |
| Price | 650 |
| Description | DSA Concepts |
| Stock | 15 |
| Author | Mark Allen |
| ISBN | 9789876543210 |
| Publisher | McGraw Hill |
| Pages | 480 |

---

## Grocery

| Field | Value |
|-------|-------|
| Product ID | G101 |
| Product Name | Rice |
| Price | 1200 |
| Description | Premium Basmati Rice |
| Stock | 100 |
| Brand | India Gate |
| Weight | 10 Kg |
| Expiry | 31-12-2027 |
| Organic | true |

---

## Grocery

| Field | Value |
|-------|-------|
| Product ID | G102 |
| Product Name | Sunflower Oil |
| Price | 180 |
| Description | Refined Cooking Oil |
| Stock | 80 |
| Brand | Fortune |
| Weight | 1 Kg |
| Expiry | 15-09-2027 |
| Organic | false |

---

# 2. Customers

## Customer 1

| Field | Value |
|-------|-------|
| Customer ID | CUS101 |
| Name | Rahul Sharma |
| Email | rahul@gmail.com |
| Phone | 9876543210 |
| Address | Chennai |

---

## Customer 2

| Field | Value |
|-------|-------|
| Customer ID | CUS102 |
| Name | Priya Reddy |
| Email | priya@gmail.com |
| Phone | 9123456789 |
| Address | Hyderabad |

---

## Customer 3

| Field | Value |
|-------|-------|
| Customer ID | CUS103 |
| Name | Arjun Kumar |
| Email | arjun@gmail.com |
| Phone | 9012345678 |
| Address | Bangalore |

---

# 3. Shopping Cart Test

## Test Case 1

Customer

```
CUS101
```

Products

```
Laptop (Qty 1)

T-Shirt (Qty 2)

Rice (Qty 1)
```

---

## Test Case 2

Customer

```
CUS102
```

Products

```
Smartphone (Qty 1)

Java Programming (Qty 2)
```

---

# 4. Order Test

Expected Order ID

```
ORD1000
```

Expected Status

```
Processing
```

GST

```
18%
```

---

# 5. Search Test Data

## Product Search

```
E101

Laptop

Electronics

1000 - 70000
```

---

## Customer Search

```
CUS101

Rahul Sharma
```

---

## Order Search

```
ORD1000
```

---

# 6. Stock Update Test

Before

```
Laptop

Stock = 10
```

Update

```
Stock = 25
```

Expected

```
Stock Updated Successfully
```

---

# 7. Delete Product Test

Delete

```
B102
```

Expected

```
Product Deleted Successfully
```

---

# 8. Cancel Order Test

Order

```
ORD1000
```

Expected Status

```
Cancelled
```

---

# 9. Low Stock Report Test

Set Stock

```
Laptop = 5

Java Book = 3
```

Expected

```
Both products appear in Low Stock Report
```

---

# 10. Validation Test

## Invalid Product ID

```
101
```

Expected

```
Invalid Product ID
```

---

## Invalid Email

```
rahulgmail.com
```

Expected

```
Invalid Email
```

---

## Invalid Phone

```
12345
```

Expected

```
Invalid Phone Number
```

---

## Invalid Quantity

```
0
```

Expected

```
Invalid Quantity
```

---

# Expected Result

All modules should execute successfully with the above test data without runtime errors.

```

This is the kind of **sample test data document** typically included in software engineering and Java OOP projects for demonstration and testing.