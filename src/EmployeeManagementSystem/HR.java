package EmployeeManagementSystem;

public class HR extends Employee {

    public HR(
            String name,
            String employeeID,
            double baseSalary) {

        super(
                name,
                employeeID,
                baseSalary,
                "Human Resources"
        );
    }

    @Override
    public double calculateSalary() {

        // HR gets a 5% bonus
        double bonus = baseSalary * 0.05;

        return baseSalary + bonus;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "HR Bonus: 5%"
        );
    }
}