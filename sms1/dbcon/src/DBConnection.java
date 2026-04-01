import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection conn = null;

        try {
            // Optional (can keep or remove)
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/stud",
                    "root",
                    "password"   
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}
