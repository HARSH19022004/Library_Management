# 📚 Library Management System  

A Spring Boot + MySQL based Library Management System to manage **students, books, and transactions** (issue & return).  
This project demonstrates **REST APIs**, **authentication with Spring Security**, and **modular service-based design**.  

---

## 🚀 Features

- **Create Admin**
- 👨‍🎓 **Student Management** – Add and manage students.  
- 📖 **Book Management** – Add books, search by author/genre.  
- 🔄 **Transactions**  
  - ➕ **Issue Book** – Assign a book to a student.  
  - ↩️ **Return Book** – Return a previously issued book, update status, calculate fines if any.  

---

## 🛠️ Tech Stack  

- **Backend:** Spring Boot (Java)  
- **Database:** MySQL , Redis
- **Authentication:** Spring Security  
- **ORM:** Hibernate / JPA  

---

## 📂 Project Modules  

src/
├── controller/ # REST controllers (Student, Book, Transaction)
├── service/ # Business logic layer
├── repository/ # JPA repositories
├── model/ # Entities (Student, Book, Transaction)
├── dto/ # Request/Response DTOs
└── config/ # Security & DB configurations


---

## ⚡ Getting Started  

### 1️⃣ Clone the Repository  

git clone https://github.com/your-username/library-management-system.git
cd library-management-system

### 2️⃣ Configure MySQL

Create a new database:

CREATE DATABASE library_db;


Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

### 3️⃣ Run the Project
./mvnw spring-boot:run


Server will start at 👉 http://localhost:8080/

**(DO LOOK ALL THE DTOS FOR POST REQUESTS**

# 📌 Example APIs
# ➕ Add Student  
POST http://localhost:8080/students
Body:
{
  "name": "Harsh Agrawal",
  "email": "harsh@example.com"
}


## 📖 Add Book
POST http://localhost:8080/books
Body:
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "genre": "Programming"
}

## 🔄 Issue Book
POST http://localhost:8080/transactions/issue?studentId=1&bookId=5

## ↩️ Return Book
POST http://localhost:8080/transactions/return?studentId=1&bookId=5

### 🌀 Example Flow

## Issue Book

POST /transactions/issue?studentId=1&bookId=5


✅ Marks book as issued and creates a transaction.

## Return Book

POST /transactions/return?studentId=1&bookId=5


✅ Marks book as available again.
✅ Updates transaction status to returned.
✅ Optionally calculates fine if overdue.

###  🎯 Future Improvements

## 📊 Dashboard for issued/returned books

## ⏰ Fine calculation system

## 🧑‍💻 User roles (Admin, Librarian, Student)



### 👤 Author

Harsh Agrawal

