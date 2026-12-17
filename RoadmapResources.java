
package careerguidance;

public class RoadmapResources {

    public static String getResource(String stepDescription) {

        switch (stepDescription) {

            case "Learn Core Java and OOP concepts":
                return "Java tutorials: https://dev.java/learn/";

            case "Practice Collections and Exception Handling":
                return "Java documentation: https://docs.oracle.com/javase/tutorial/";

            case "Learn SQL and MySQL":
                return "MySQL tutorials: https://dev.mysql.com/doc/";

            case "Understand JDBC":
                return "JDBC tutorial: https://docs.oracle.com/javase/tutorial/jdbc/";

            case "Learn Spring Boot":
                return "Spring guides: https://spring.io/guides";

            case "Build a Java application":
                return "Practice Java projects: https://github.com/topics/java-project";

            default:
                return "No learning resource available.";
        }
    }
}
