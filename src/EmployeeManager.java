package src;
import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    // Add employee
    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee added successfully!");
    }

    // Display all employees
    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n========== EMPLOYEE LIST ==========");

        for (Employee employee : employees) {
            employee.displayEmployee();
        }

        System.out.println("===================================");
    }

    // Search employee
    public void searchEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                System.out.println("\nEmployee found:");
                employee.displayEmployee();
                return;
            }
        }

        System.out.println("Employee with ID " + id + " not found.");
    }

    // Update salary
    public void updateSalary(int id, double newSalary) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                employee.setSalary(newSalary);
                System.out.println("Salary updated successfully!");
                return;
            }
        }

        System.out.println("Employee with ID " + id + " not found.");
    }

    // Delete employee
    public void deleteEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                employees.remove(employee);
                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee with ID " + id + " not found.");
    }
}