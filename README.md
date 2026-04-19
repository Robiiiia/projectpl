This project is a Java-based application for managing employee records.
It demonstrates Object-Oriented Programming (OOP), database integration, and a graphical user interface (GUI).

The system allows users to add, view, delete, search, and export employee data

Objectives
• Implement CRUD operations
• Apply OOP principles (Encapsulation, Inheritance, Polymorphism)
• Build a layered architecture
• Use SQLite database with JDBC
• Create a GUI using Swing

Features

Employee Management
• Add employee
• View employee list
• Delete employee

Authentication
• Login system
• Default credentials:
• Username: admin
• Password: admin
• Role-based access

GUI (Graphical Interface)
• Built using Java Swing
• Dashboard with employee table
• Dialog for adding employees

Search
• Search employees by name
• Dynamic filtering

Export
• Export data to CSV
• Export data to JSON

Project Structure

src/
├── model/
├── dao/
├── service/
├── database/
├── gui/
├── util/
└── exceptions/


OOP Concepts

Encapsulation
• Private fields with getters

Inheritance
• Employee extends Person

Polymorphism
• Method overriding

Technologies Used
• Java
• Swing (GUI)
• SQLite (JDBC)
• File handling (CSV, JSON)

How to Run????
1. Open project in IntelliJ IDEA
2. Run Main.java
3. Login using admin/admin


![Dashboard](screenshots/dashboard.png)

![Add Employee](screenshots/add_employee.png)
