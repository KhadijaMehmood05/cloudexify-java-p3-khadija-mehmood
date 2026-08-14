package EmployeeManagementSystem;

public class Developer extends Employee {

    private int yearsExperience;

    public Developer(
            String name,
            String employeeID,
            double baseSalary,
            int yearsExperience) {

        super(
                name,
                employeeID,
                baseSalary,
                "Development"
        );

        this.yearsExperience = yearsExperience;
    }

    @Override
    public double calculateSalary() {

        double bonus;

        if (yearsExperience >= 5) {
            bonus = baseSalary * 0.20;
        } else {
            bonus = baseSalary * 0.10;
        }

        return baseSalary + bonus;
    }

    public int getYearsExperience() {

        return yearsExperience;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Years Experience: "
                        + yearsExperience
        );
    }
}