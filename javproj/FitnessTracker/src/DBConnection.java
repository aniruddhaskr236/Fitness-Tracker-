import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            // Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/fitness_tracker",
                    "root",
                    "Aniskr236@"
            );

            System.out.println("Database connected successfully!");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        }
    }
}