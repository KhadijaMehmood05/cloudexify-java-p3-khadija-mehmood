# Employee Management System

## CloudExify Java Internship — Project 3

A GUI-based Employee Management System developed in Java using Swing.

This project demonstrates important Object-Oriented Programming concepts including inheritance, polymorphism, abstraction, exception handling, ArrayList, and file handling.

## Features

- Add employees
- Edit employees
- Delete employees
- Display all employees
- Search employee by ID
- Search results displayed in a separate window
- Sort employees by salary
- Sorted results displayed in a separate window
- Automatic salary calculation
- Input validation
- Exception handling
- File-based data storage
- Automatic loading of saved employees when the application starts
- Black and gold GUI theme

## Employee Types

### Manager

Manager salary is calculated as:

Base Salary + Manager Bonus

### Developer

Developer salary is calculated according to experience:

- 5 or more years: 20% bonus
- Less than 5 years: 10% bonus

### HR

HR employees receive a 5% bonus on their base salary.

## OOP Concepts Used

### Inheritance

Manager, Developer, and HR inherit from the Employee parent class.

### Polymorphism

Each employee type overrides the `calculateSalary()` method.

### Abstraction

Employee is an abstract class containing the abstract `calculateSalary()` method.

### Encapsulation

Employee information is managed through class fields and getter methods.

## Technologies

- Java
- Java Swing
- Object-Oriented Programming
- ArrayList
- File Handling
- Serialization

## File Storage

Employee information is stored using a data file.

The application automatically loads saved employee data when it starts.

Employee data is updated after:

- Adding an employee
- Editing an employee
- Deleting an employee

## How to Run

1. Open the project in Eclipse or another Java IDE.
2. Make sure all Java files are inside the `EmployeeManagementSystem` package.
3. Run `EmployeeApp.java`.
4. Use the GUI to add, edit, delete, search, and sort employees.
5. Employee information is automatically saved.

## Salary Examples

### Manager

Base Salary: 50,000  
Bonus: 10,000  
Final Salary: 60,000

### Developer

Base Salary: 40,000  
Experience: 6 years  
Bonus: 20%  
Final Salary: 48,000

### HR

Base Salary: 45,000  
Bonus: 5%  
Final Salary: 47,250

## Project Status

Completed as part of the CloudExify Java Internship 2026.

## Author

Khadija Mehmood