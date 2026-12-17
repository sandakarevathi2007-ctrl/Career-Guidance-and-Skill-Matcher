
package careerguidance;

public class DBConfig {

    public static final String URL =
            "jdbc:mysql://localhost:3306/career_guidance";

    public static final String USER = "root";

    public static final String PASSWORD =
            System.getenv("DB_PASSWORD");
}

