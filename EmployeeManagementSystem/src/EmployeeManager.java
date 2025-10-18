import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeeManager {

    public static void manageEmployee(Scanner sc, Connection conn) {
        int choice = 0;
        try {
            while (choice != 5) {
                System.out.println("\n--- Employee Menu ---");
                System.out.println("1. Add Employee");
                System.out.println("2. Update Employee");
                System.out.println("3. Delete Employee");
                System.out.println("4. Show All Employees");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addEmployee(sc, conn);
                    case 2 -> updateEmployee(sc, conn);
                    case 3 -> deleteEmployee(sc, conn);
                    case 4 -> showEmployees(conn);
                    case 5 -> System.out.println("Returning to main menu...");
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addEmployee(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter DOB (YYYY-MM-DD): ");
        String dob = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        System.out.print("Enter Department ID: ");
        int deptId = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO Employee(name, dob, address, dept_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dob);
            ps.setString(3, address);
            ps.setInt(4, deptId);
            int rows = ps.executeUpdate();
            System.out.println(rows + " employee added.");
        }
    }

    private static void updateEmployee(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Employee ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter DOB (YYYY-MM-DD): ");
        String dob = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        System.out.print("Enter Department ID: ");
        int deptId = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE Employee SET name=?, dob=?, address=?, dept_id=? WHERE eid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dob);
            ps.setString(3, address);
            ps.setInt(4, deptId);
            ps.setInt(5, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " employee updated.");
        }
    }

    private static void deleteEmployee(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Employee ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Employee WHERE eid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " employee deleted.");
        }
    }

    private static void showEmployees(Connection conn) throws Exception {
        String sql = "SELECT * FROM Employee";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nID\tName\tDOB\t\tAddress\tDepartment ID");
            while (rs.next()) {
                System.out.println(rs.getInt("eid") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getDate("dob") + "\t" +
                        rs.getString("address") + "\t" +
                        rs.getInt("dept_id"));
            }
        }
    }
}
