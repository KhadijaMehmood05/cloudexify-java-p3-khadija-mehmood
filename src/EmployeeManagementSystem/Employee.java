package EmployeeManagementSystem;
import java.io.Serializable;
public abstract class Employee implements Serializable {

    protected String name;
    protected String employeeID;
    protected double baseSalary;
    protected String department;

    public Employee(String name, String employeeID,
                    double baseSalary, String department) {

        this.name = name;
        this.employeeID = employeeID;
        this.baseSalary = baseSalary;
        this.department = department;
    }

    // Polymorphic method
    public abstract double calculateSalary();

    public String getName() {
        return name;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return calculateSalary();
    }

    public void displayInfo() {
        System.out.println(
                name + " (" + employeeID + ") - " + department
        );
    }
}