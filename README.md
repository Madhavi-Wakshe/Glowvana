# 🌸 Glowvana – Premium Beauty & Cosmetics E-Commerce Website

Glowvana is a premium beauty and cosmetics e-commerce web application developed using Java Spring Boot. It provides customers with an elegant shopping experience and separate dashboards for Admin and Super Admin to manage the platform.

## ✨ Project Overview

Glowvana is designed to make online beauty shopping simple, convenient, and user-friendly. Customers can explore beauty products, manage their wishlist and cart, place orders, and choose Cash on Delivery as their payment method.

## 🚀 Key Features

### 👩 Customer Features
- Customer Registration and Login
- Browse Beauty Products
- Product Categories
- Shopping Cart
- Wishlist Management
- Buy Now and Checkout
- Order Management
- Cash on Delivery Payment

### 👨‍💼 Admin Features
- Admin Login
- Admin Dashboard
- Product Management
- Order Management
- Customer Order Status Updates

### 👑 Super Admin Features
- Separate Super Admin Login
- Super Admin Dashboard
- Admin Management
- Activate and Deactivate Admin Accounts
- Admin Status Monitoring

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend Development |
| Spring Boot | Application Framework |
| Spring MVC | Web Development |
| Spring Data JPA | Database Operations |
| MySQL | Database |
| Thymeleaf | Template Engine |
| HTML5 | Structure |
| CSS3 | Styling |
| JavaScript | Interactive Features |
| Maven | Dependency Management |

## 📂 Project Structure

```text
Glowvana/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/glowvana/glowvana/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## ⚙️ Installation and Setup

1. Clone this repository.
2. Open the project in Eclipse or Spring Tool Suite.
3. Create a MySQL database named `glowvana_db`.
4. Configure your database credentials using environment variables:
   - `DB_USERNAME`
   - `DB_PASSWORD`
5. Configure Super Admin credentials:
   - `GLOWVANA_SUPER_ADMIN_EMAIL`
   - `GLOWVANA_SUPER_ADMIN_PASSWORD`
6. Update the database connection settings if required.
7. Run `GlowvanaApplication.java` as a Spring Boot Application.
8. Open your browser and visit:

```text
http://localhost:8081
```

## 💳 Payment Method

Currently supported payment method:

- Cash on Delivery (COD)

## 🎯 Project Objective

The main objective of Glowvana is to develop a full-stack e-commerce web application that demonstrates Java backend development, database integration, authentication, role-based dashboards, and online shopping functionality.

## 👩‍💻 Developer

**Madhavi Wakshe**

GitHub: [Madhavi-Wakshe](https://github.com/Madhavi-Wakshe)

## 📌 Project Status

Developed as a Java Full Stack E-Commerce Project.

---

⭐ If you find this project interesting, consider giving it a star!
