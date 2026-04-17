# 🎓 Student Management System (MySQL + JDBC)

## 📌 Project Overview

This is a **Java-based Student Management System** integrated with **MySQL database** using **JDBC**.
It performs all major database operations like **Create, Read, Update, Delete (CRUD)** with transaction support and connection pooling.

---

## 🚀 Features

* Add, update, delete, and view student records
* MySQL database integration
* JDBC connection pooling
* DAO (Data Access Object) pattern
* PreparedStatement for secure queries
* Transaction management for data consistency
* Reusable database utility classes
* Basic backup and recovery support

---

## 🛠️ Technologies Used

* Java (Core Java)
* MySQL Database
* JDBC
* Apache DBCP (Connection Pooling)
* SQL (Stored Procedures)

---

## 🏗️ Project Structure

```
project/
├── DatabaseConfig.java
├── DBUtil.java
├── Student.java
├── StudentDAO.java
├── StudentDAOImpl.java
├── Main.java
```

---

## 🧠 Concepts Used

* JDBC Connection
* Connection Pooling
* DAO Pattern
* CRUD Operations
* Transactions
* Stored Procedures

---

## ⚙️ How to Run

### 1️⃣ Setup Database

* Create MySQL database:

```sql
CREATE DATABASE student_management;
```

* Create required tables (Student, etc.)

---

### 2️⃣ Configure Database

Update:

```java
URL = jdbc:mysql://localhost:3306/student_management
USER = root
PASSWORD = your_password
```

---

### 3️⃣ Add Dependencies

Add MySQL JDBC Driver:

* `mysql-connector-j.jar`
* Apache DBCP jars (if used)

---

### 4️⃣ Run Project

* Open in Eclipse / IntelliJ
* Run `Main.java`

---

## 📊 CRUD Operations

* ➕ Add Student
* 📄 View Students
* ✏️ Update Student
* ❌ Delete Student

---

## 🔄 Advanced Features

* Transaction management (commit/rollback)
* Stored procedures for complex queries
* Connection pooling for performance
* Reusable DB utilities

---

## 📌 Sample Output

```
Student Added Successfully
Student List:
ID: 1, Name: Rutuja, Marks: 85

Update Successful
Delete Successful
```

---

## 🎯 Future Enhancements

* GUI using JavaFX / Swing
* Login system (Admin/Student)
* Report generation
* Spring Boot migration

---


