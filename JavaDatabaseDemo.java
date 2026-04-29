import java.sql.*;
import java.util.Scanner;
public class JavaDatabaseDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String url = "jdbc:mysql://localhost:3306/javadatabase";
        String user = "root";
        String password = "";
        String query = "SELECT id, lname, fname, mi FROM student";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            

            System.out.println("Existing Students in the database:");
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String lname = resultSet.getString("lname");
                String fname = resultSet.getString("fname");
                String mi = resultSet.getString("mi");
                System.out.println("ID: " + id + ", Last Name: " + lname + ", First Name: " + fname  + ", MI: " + mi);

              
            }
                System.out.println();
                System.out.println("Add a new student to the database.");
                System.out.print("Enter Student ID: ");
                String studentid = sc.nextLine();

                System.out.print("Enter Last Name: ");
                String lname = sc.nextLine();

                System.out.print("Enter First Name: ");
                String fname = sc.nextLine();

                System.out.print("Enter Middle Initial: ");
                String mi = sc.nextLine();

                String insert = "INSERT INTO student (studentid, lname, fname, mi) VALUES (?, ?, ?, ?)";
                PreparedStatement p = connection.prepareStatement(insert);

                p.setString(1, studentid);
                p.setString(2, lname);
                p.setString(3, fname);
                p.setString(4, mi);


                p.executeUpdate();
                System.out.println("Successfully added the student: " + studentid +", "+ lname +", " + fname + ", " + mi );

            resultSet.close();
            statement.close();
            connection.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}

// PS D:\JavaDatabaseOOP\DatabaseDemo> javac -cp ".;lib\mysql-connector-j-9.2.0.jar" JavaDatabaseDemo.java
// PS D:\JavaDatabaseOOP\DatabaseDemo> java -cp ".;lib\mysql-connector-j-9.2.0.jar" JavaDatabaseDemo
