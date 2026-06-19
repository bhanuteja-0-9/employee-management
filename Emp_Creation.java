import java.sql.*;

public class Emp_Creation {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/mits";
        String user = "root";
        String password = "root";

        try(Connection b = DriverManager.getConnection(url, user, password)){

            System.out.println("Database connected Successfully");

            Statement stmt =
                    b.createStatement();
                    int s= stmt.executeUpdate("create table emp"+
            "(emp_id int primary key,"
                +"emp_name varchar(20),emp_jobroll varchar(20),emp_hire Date ,salary int);");
                System.out.println("Table created  Succefully"+ s);
    
}
catch(SQLException e){
            e.printStackTrace();
        }

}
}