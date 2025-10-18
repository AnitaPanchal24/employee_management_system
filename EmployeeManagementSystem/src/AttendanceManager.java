import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AttendanceManager {

    public static void manageAttendance(Scanner sc, Connection conn) {
        int choice = 0;
        try {
            while (choice != 5) {
                System.out.println("\n--- Attendance Menu ---");
                System.out.println("1. Add Attendance");
                System.out.println("2. Update Attendance");
                System.out.println("3. Delete Attendance");
                System.out.println("4. Show All Attendance");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> addAttendance(sc, conn);
                    case 2 -> updateAttendance(sc, conn);
                    case 3 -> deleteAttendance(sc, conn);
                    case 4 -> showAttendance(conn);
                    case 5 -> System.out.println("Returning to main menu...");
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addAttendance(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Employee ID: ");
        int eid = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter Status (Present/Absent): ");
        String status = sc.nextLine();

        String sql = "INSERT INTO Attendance(eid, att_date, status) VALUES(?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eid);
            ps.setString(2, date);
            ps.setString(3, status);
            int rows = ps.executeUpdate();
            System.out.println(rows + " attendance added.");
        }
    }

    private static void updateAttendance(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Attendance ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Status (Present/Absent): ");
        String status = sc.nextLine();

        String sql = "UPDATE Attendance SET status=? WHERE att_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " attendance updated.");
        }
    }

    private static void deleteAttendance(Scanner sc, Connection conn) throws Exception {
        System.out.print("Enter Attendance ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Attendance WHERE att_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " attendance deleted.");
        }
    }

    private static void showAttendance(Connection conn) throws Exception {
        String sql = "SELECT * FROM Attendance";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nAttendanceID\tEmployeeID\tDate\t\tStatus");
            while (rs.next()) {
                System.out.println(rs.getInt("att_id") + "\t\t" +
                        rs.getInt("eid") + "\t\t" +
                        rs.getDate("att_date") + "\t" +
                        rs.getString("status"));
            }
        }
    }
}
