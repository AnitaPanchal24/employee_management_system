import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ProjectManager {

    public static void manageProject(Scanner sc, Connection conn) {
        int choice = 0;
        try {
            while (choice != 5) {
                System.out.println("\n--- Project Menu ---");
                System.out.println("1. Add Project");
                System.out.println("2. Update Project");
                System.out.println("3. Delete Project");
                System.out.println("4. Show All Projects");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addProject(sc, conn);
                    case 2 -> updateProject(sc, conn);
                    case 3 -> deleteProject(sc, conn);
                    case 4 -> showProjects(conn);
                    case 5 -> System.out.println("Returning to main menu...");
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addProject(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Project Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        int eid = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO Project(proj_name, eid) VALUES(?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, eid);
            int rows = ps.executeUpdate();
            System.out.println(rows + " project added.");
        }
    }

    private static void updateProject(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Project ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter New Project Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        int eid = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE Project SET proj_name=?, eid=? WHERE proj_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, eid);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " project updated.");
        }
    }

    private static void deleteProject(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Project ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Project WHERE proj_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " project deleted.");
        }
    }

    private static void showProjects(Connection conn) throws Exception {
        String sql = "SELECT * FROM Project";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nProjectID\tProject Name\tEmployee ID");
            while (rs.next()) {
                System.out.println(rs.getInt("proj_id") + "\t\t" +
                        rs.getString("proj_name") + "\t\t" +
                        rs.getInt("eid"));
            }
        }
    }
}
