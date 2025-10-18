import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SalaryManager {

    public static void manageSalary(Scanner sc, Connection conn) {
        int choice = 0;
        try {
            while (choice != 5) {
                System.out.println("\n--- Salary Menu ---");
                System.out.println("1. Add Salary");
                System.out.println("2. Update Salary");
                System.out.println("3. Delete Salary");
                System.out.println("4. Show All Salaries");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addSalary(sc, conn);
                    case 2 -> updateSalary(sc, conn);
                    case 3 -> deleteSalary(sc, conn);
                    case 4 -> showSalaries(conn);
                    case 5 -> System.out.println("Returning to main menu...");
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addSalary(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Employee ID: ");
        int eid = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Basic Salary: ");
        int basic = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Bonus: ");
        int bonus = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO Salary(eid, basic, bonus) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eid);
            ps.setInt(2, basic);
            ps.setInt(3, bonus);
            int rows = ps.executeUpdate();
            System.out.println(rows + " salary record added.");
        }
    }

    private static void updateSalary(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Salary ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Basic Salary: ");
        int basic = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Bonus: ");
        int bonus = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE Salary SET basic=?, bonus=? WHERE salary_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, basic);
            ps.setInt(2, bonus);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " salary record updated.");
        }
    }

    private static void deleteSalary(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Salary ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Salary WHERE salary_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " salary record deleted.");
        }
    }

    private static void showSalaries(Connection conn) throws Exception {
        String sql = "SELECT * FROM Salary";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nSalaryID\tEID\tBasic\tBonus");
            while (rs.next()) {
                System.out.println(rs.getInt("salary_id") + "\t" +
                        rs.getInt("eid") + "\t" +
                        rs.getInt("basic") + "\t" +
                        rs.getInt("bonus"));
            }
        }
    }
}
