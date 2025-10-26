# 📦 Inventory & Order Management System

A Java desktop application for managing store products and customer orders.  
The system allows you to add, edit, and remove products, create and manage orders, and automatically generate delivery status depending on product stock.  
It also includes an integrated email notification feature using the **Sendinblue / Brevo API**.

---

## 🚀 Features

### ✅ Products Management
- Add new products with price, stock quantity, and description
- Edit product information
- Remove products (unless used in an order)
- Automatic product reference ID generation

### ✅ Orders Management
- Create orders for customers
- Orders may be **Delivered** automatically if stock is available
- Orders stay **Pending** when stock is insufficient
- Modify or remove orders (unless already delivered)
- Automatic order number generation

### ✅ Email Sending (Brevo / Sendinblue)
- Sends a summary of delivered orders to a specified email
- Uses secure `.env` environment variable to store API key
- Supports file attachments

---

## 🏗️ Architecture

| Layer | Responsibility | Classes |
|------|---------------|---------|
| **Model** | Data representation | `Product`, `Order`, `Site` |
| **Controller** | Handles UI → Business logic | `ProductController`, `OrderController`, `SendEmailController` |
| **Service** | Business rules & validation | `ProductService`, `OrderService` |
| **Persistence** | File saving + ID generation | `WriteFilesTask`, `IdsGenerator` |
| **UI (Swing)** | Desktop user interface | `GUISite`, `Formulaire`, others |

---

## 🖥️ Technologies Used

- **Java 17+**
- **Swing (GUI)**
- **Sendinblue / Brevo Transactional Email API**
- **java-dotenv** for environment variable management
- **JUnit 5** for testing

---

## 🔐 Environment Variables

Create a `.env` file in the project root:

