package JDBC.drive;
	import java.sql.*;
	import java.util.Scanner;

	public class Student{

	    public static void main(String[] args) {

	        Connection con = null;
	        Scanner sc = new Scanner(System.in);

	        try {
	            // Load JDBC Driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Connect to database
	            con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/aslamdb", "root", "");

	            int choice;

	            do {
	                System.out.println("\n--- Student Management Menu ---");
	                System.out.println("1. Add Student");
	                System.out.println("2. View Students");
	                System.out.println("3. Search Student");
	                System.out.println("4. Update Student");
	                System.out.println("5. Delete Student");
	                System.out.println("6. Exit");
	                System.out.print("Choice: ");
	                choice = sc.nextInt();
	                sc.nextLine();

	                switch (choice) {

	                    // ---------------- Add Student ----------------
	                    case 1:
	                        System.out.print("Enter Roll No: ");
	                        int roll_no= sc.nextInt();
	                        sc.nextLine();

	                        System.out.print("Enter Name: ");
	                        String name = sc.nextLine();

	                        System.out.print("Enter Age: ");
	                        int age = sc.nextInt();

	                        try (PreparedStatement pst = con.prepareStatement(
	                                "INSERT INTO student (roll_No, name, age) VALUES (?, ?, ?)")) {

	                            pst.setInt(1, roll_no);
	                            pst.setString(2, name);
	                            pst.setInt(3, age);

	                            pst.executeUpdate();
	                            System.out.println("Student Added!");

	                        } catch (SQLException e) {
	                            System.out.println("Error: " + e.getMessage());
	                        }
	                        break;

	                    // ---------------- View Students ----------------
	                    case 2:
	                        try (Statement st = con.createStatement();
	                             ResultSet rs = st.executeQuery("SELECT * FROM student")) {

	                            System.out.println("\n--- Student List ---");

	                            while (rs.next()) {
	                                System.out.println("Roll No: " + rs.getInt("roll_No")
	                                        + ", Name: " + rs.getString("name")
	                                        + ", Age: " + rs.getInt("age"));
	                            }
	                        }
	                        break;

	                    // ---------------- Search Student ----------------
	                    case 3:
	                        System.out.print("Enter Roll No: ");
	                        int searchRoll = sc.nextInt();

	                        try (PreparedStatement pst = con.prepareStatement(
	                                "SELECT * FROM student WHERE roll_No = ?")) {

	                            pst.setInt(1, searchRoll);
	                            ResultSet rs = pst.executeQuery();

	                            if (rs.next()) {
	                                System.out.println("Student Found:");
	                                System.out.println("Roll No: " + rs.getInt("roll_No"));
	                                System.out.println("Name    : " + rs.getString("name"));
	                                System.out.println("Age     : " + rs.getInt("age"));
	                            } else {
	                                System.out.println("Student with this Roll No does not exist.");
	                            }
	                        }
	                        break;

	                    // ---------------- Update Student ----------------
	                    case 4:
	                        System.out.print("Enter Roll No: ");
	                        int upRoll = sc.nextInt();
	                        sc.nextLine();

	                        System.out.print("Enter New Name: ");
	                        String newName = sc.nextLine();

	                        System.out.print("Enter New Age: ");
	                        int newAge = sc.nextInt();

	                        try (PreparedStatement pst = con.prepareStatement(
	                                "UPDATE student SET name = ?, age = ? WHERE roll_No = ?")) {

	                            pst.setString(1, newName);
	                            pst.setInt(2, newAge);
	                            pst.setInt(3, upRoll);

	                            int rows = pst.executeUpdate();

	                            if (rows > 0)
	                                System.out.println("Student Updated!");
	                            else
	                                System.out.println("Roll No Not Found.");

	                        }
	                        break;

	                    // ---------------- Delete Student ----------------
	                    case 5:
	                        System.out.print("Enter Roll No: ");
	                        int delRoll = sc.nextInt();

	                        try (PreparedStatement pst = con.prepareStatement(
	                                "DELETE FROM student WHERE roll_No = ?")) {

	                            pst.setInt(1, delRoll);
	                            int rows = pst.executeUpdate();

	                            if (rows > 0)
	                                System.out.println("Student Deleted!");
	                            else
	                                System.out.println("Roll No Not Found.");
	                        }
	                        break;

	                    // ---------------- Exit ----------------
	                    case 6:
	                        System.out.println("Exiting...");
	                        break;

	                    default:
	                        System.out.println("Invalid Choice!");
	                }

	            } while (choice != 6);

	        } catch (ClassNotFoundException e) {
	            System.out.println("JDBC Driver Not Found.");
	        } catch (SQLException e) {
	            System.out.println("Database Error: " + e.getMessage());
	        } finally {
	            try {
	                if (con != null) con.close();
	            } catch (SQLException ignored) {}
	            sc.close();
	        }
	    }
	}
