import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DepartmentManager {

    public static void manageDepartment(Scanner sc, Connection conn) {
        int choice = 0;
        try {
            while (choice != 5) {
                System.out.println("\n--- Department Menu ---");
                System.out.println("1. Add Department");
                System.out.println("2. Update Department");
                System.out.println("3. Delete Department");
                System.out.println("4. Show All Departments");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addDepartment(sc, conn);
                    case 2 -> updateDepartment(sc, conn);
                    case 3 -> deleteDepartment(sc, conn);
                    case 4 -> showDepartments(conn);
                    case 5 -> System.out.println("Returning to main menu...");
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addDepartment(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Department Name: ");
        String name = sc.nextLine();

        String sql = "INSERT INTO Department(dept_name) VALUES(?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            int rows = ps.executeUpdate();
            System.out.println(rows + " department added.");
        }
    }

    private static void updateDepartment(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Department ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        String sql = "UPDATE Department SET dept_name=? WHERE dept_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " department updated.");
        }
    }

    private static void deleteDepartment(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Department ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Department WHERE dept_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " department deleted.");
        }
    }

    private static void showDepartments(Connection conn) throws Exception {
        String sql = "SELECT * FROM Department";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nID\tDepartment Name");
            while (rs.next()) {
                System.out.println(rs.getInt("dept_id") + "\t" + rs.getString("dept_name"));
            }
        }
    }
}
