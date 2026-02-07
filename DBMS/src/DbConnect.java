import java.sql.*;

public class DbConnect {
    public static void main(String[] args) {
        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school",
                "root",
                "srija30"
            );

            System.out.println("Connected to SCHOOL database successfully!");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute Query (example)
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            // 5. Process Result
            while (rs.next()) {
                System.out.println(
                    rs.getString(1) + " " +
                    rs.getInt(2) + " " +
                    rs.getInt(3)
                );
            }

            // 6. Close Connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
