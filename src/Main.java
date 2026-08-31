package src;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeManager manager = new EmployeeManager();

        // Adding some default employees
        manager.addEmployee(
            new Employee(101, "Rahul", "IT", 45000)
        );

        manager.addEmployee(
            new Employee(102, "Priya", "HR", 40000)
        );

        manager.addEmployee(
            new Employee(103, "Amit", "Finance", 50000)
        );

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee employee =
                        new Employee(id, name, department, salary);

                    manager.addEmployee(employee);

                    break;

                case 2:

                    manager.displayEmployees();

                    break;

                case 3:

                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();

                    manager.searchEmployee(searchId);

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    manager.updateSalary(updateId, newSalary);

                    break;

                case 5:

                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = sc.nextInt();

                    manager.deleteEmployee(deleteId);

                    break;

                case 6:

                    System.out.println(
                        "Thank you for using Employee Management System!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}