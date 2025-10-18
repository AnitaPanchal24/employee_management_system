import java.sql.Connection;
import java.util.Scanner;

public class EmployeeProject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (Connection conn = DBConnection.getConnection()) {

            if (conn != null) {
                System.out.println("Database connected successfully.");
            } else {
                System.out.println("Connection failed. Exiting...");
                return;
            }

            int choice = 0;

            while (choice != 6) {
                System.out.println("\n--- Employee Management System ---");
                System.out.println("1. Manage Departments");
                System.out.println("2. Manage Employees");
                System.out.println("3. Manage Salary");
                System.out.println("4. Manage Projects");
                System.out.println("5. Manage Attendance");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a number.");
                    continue;
                }

                switch (choice) {
                    case 1 -> DepartmentManager.manageDepartment(sc, conn);
                    case 2 -> EmployeeManager.manageEmployee(sc, conn);
                    case 3 -> SalaryManager.manageSalary(sc, conn);
                    case 4 -> ProjectManager.manageProject(sc, conn);
                    case 5 -> AttendanceManager.manageAttendance(sc, conn);
                    case 6 -> System.out.println("Exiting program. Bye!");
                    default -> System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
