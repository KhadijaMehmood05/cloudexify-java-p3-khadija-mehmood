package EmployeeManagementSystem;

public class Manager extends Employee {

    private double managerBonus;

    public Manager(
            String name,
            String employeeID,
            double baseSalary,
            double managerBonus) {

        super(
                name,
                employeeID,
                baseSalary,
                "Management"
        );

        this.managerBonus = managerBonus;
    }

    @Override
    public double calculateSalary() {

        return baseSalary + managerBonus;
    }

    public double getManagerBonus() {

        return managerBonus;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Manager Bonus: " + managerBonus
        );
    }
}