
package careerguidance;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static boolean messageDisplayed = false;

    public static Connection getConnection() {

        if (DBConfig.PASSWORD == null ||
                DBConfig.PASSWORD.isEmpty()) {

            System.out.println("Database password not configured!");
            return null;
        }

        try {

            Connection con = DriverManager.getConnection(
                    DBConfig.URL,
                    DBConfig.USER,
                    DBConfig.PASSWORD
            );

            synchronized (DBConnection.class) {

                if (!messageDisplayed) {
                    System.out.println(
                            "Database connected successfully!"
                    );
                    messageDisplayed = true;
                }
            }

            return con;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}
