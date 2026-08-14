package EmployeeManagementSystem;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME =
            "employees.dat";


    // Save employees to file
    public static void saveEmployees(
            ArrayList<Employee> employees) {

        try {

            FileOutputStream fileOutput =
                    new FileOutputStream(FILE_NAME);

            ObjectOutputStream objectOutput =
                    new ObjectOutputStream(fileOutput);

            objectOutput.writeObject(employees);

            objectOutput.close();
            fileOutput.close();

        } catch (Exception e) {

            System.out.println(
                    "Error saving employees: "
                            + e.getMessage()
            );
        }
    }


    // Load employees from file
    @SuppressWarnings("unchecked")
    public static ArrayList<Employee> loadEmployees() {

        try {

            FileInputStream fileInput =
                    new FileInputStream(FILE_NAME);

            ObjectInputStream objectInput =
                    new ObjectInputStream(fileInput);

            ArrayList<Employee> employees =
                    (ArrayList<Employee>)
                            objectInput.readObject();

            objectInput.close();
            fileInput.close();

            return employees;

        } catch (Exception e) {

            // File does not exist yet
            return new ArrayList<Employee>();
        }
    }
}