import java.sql.*;
import java.util.Scanner;

class Employee {

    static String url = "jdbc:mysql://localhost:3306/mits";
    static String user = "root";
    static String password = "root";

    public static void addEmp() throws Exception {

        try (Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt =
                    con.prepareStatement("INSERT INTO emp VALUES (?,?,?,?, ?)")) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter ID: ");
            int emp_id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String emp_name = sc.nextLine();
            sc.nextLine();
            System.out.print("Enter Job Role: ");
            String emp_jobroll = sc.nextLine();
            System.out.print("Enter Hire Date (YYYY-MM-DD): ");
            String emp_hire = sc.nextLine();
            System.out.print("Enter Salary: ");
            int salary = sc.nextInt();


            stmt.setInt(1, emp_id);
            stmt.setString(2, emp_name);
            stmt.setString(3, emp_jobroll);
            stmt.setString(4, emp_hire);
            stmt.setInt(5, salary);


            int rows = stmt.executeUpdate();

            System.out.println(rows + " row inserted successfully.");
        }
    }

    public static void display_emp() throws Exception {

        try (Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM emp")) {
                System.out.print("Enter ID to display: ");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                        rs.getString("emp_name")+" "+
                        rs.getString("emp_jobroll")+" "+
                        rs.getString("emp_hire")+" "+
                        rs.getInt("salary"));
            }
        }
    }

    public static void search_emp() throws Exception {
        try (Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = con.prepareStatement("SELECT * FROM emp WHERE emp_id = ?")) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter ID to search: ");
            int emp_id = sc.nextInt();

            stmt.setInt(1, emp_id);

            ResultSet rs = stmt.executeQuery();


            if (rs.next()) {
                System.out.println(
                    rs.getInt("emp_id") + " " +
                    rs.getString("emp_name")+" "+
                    rs.getString("emp_jobroll")+" "+
                    rs.getString("emp_hire")+" "+
                    rs.getInt("salary"));
            } else {
                System.out.println("Employee not found");
            }
        }
    }

    public static void delete_emp() throws Exception {
        try (Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = con.prepareStatement("DELETE FROM emp WHERE emp_id = ?")) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter ID to delete: ");
            int emp_id = sc.nextInt();

            stmt.setInt(1, emp_id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee not found.");
            }
        }
    }
public static void display_column() throws Exception {

    try (Connection con = DriverManager.getConnection(url, user, password)) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter column name: ");
        String column = sc.next();

        String query = "SELECT " + column + " FROM emp";

        try (Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                System.out.println(rs.getString(1));

            }
        }
    }
}

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Add Employee");
        System.out.println("2. Display Employee Details");
        System.out.println("3. Search Employee");
        System.out.println("4. Delete Employee");

        System.out.println("5. Display Names");

        System.out.println("6. Exit");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
while(choice!=6){
        switch (choice) {
            case 1:
                addEmp();
                break;

            case 2:
                display_emp();
                break;
                
            case 3:
                search_emp();
                break;

            case 4:
                delete_emp();
                break;
            case 5:
                display_column();
                break;


            case 6:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid Choice");
        }
        System.out.println("1. Add Employee");
        System.out.println("2. Display Employee Details");
        System.out.println("3. Search Employee");
        System.out.println("4. Delete Employee");

        System.out.println("5. Display Names");

        System.out.println("6. Exit");

        System.out.print("Enter choice: ");
        choice = sc.nextInt();
    }

        sc.close();
    }
}