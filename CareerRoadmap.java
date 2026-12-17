
package careerguidance;

public class CareerRoadmap {

    public static String[] getRoadmap(String roleName) {

        switch (roleName.toLowerCase()) {

            case "java developer":
                return new String[]{
                    "Learn Core Java and OOP concepts",
                    "Practice Collections and Exception Handling",
                    "Learn SQL and MySQL",
                    "Understand JDBC",
                    "Learn Spring Boot",
                    "Build a Java application"
                };

            case "python developer":
                return new String[]{
                    "Learn Python fundamentals",
                    "Practice Functions and Data Structures",
                    "Learn OOP in Python",
                    "Learn SQL and MySQL",
                    "Explore Python libraries",
                    "Build a Python project"
                };

            case "frontend developer":
                return new String[]{
                    "Learn HTML",
                    "Practice CSS and responsive design",
                    "Learn JavaScript",
                    "Understand DOM manipulation",
                    "Learn React",
                    "Build responsive websites"
                };

            case "full stack developer":
                return new String[]{
                    "Learn HTML and CSS",
                    "Learn JavaScript",
                    "Understand React",
                    "Learn Java and OOP",
                    "Practice SQL and MySQL",
                    "Build a full stack application"
                };

            case "database developer":
                return new String[]{
                    "Learn SQL fundamentals",
                    "Practice MySQL queries",
                    "Understand Database Design",
                    "Learn Joins and Subqueries",
                    "Practice Database Optimization",
                    "Build a database project"
                };

            default:
                return new String[]{
                    "Learn the fundamentals of the career",
                    "Practice relevant technical skills",
                    "Build practical projects"
                };
        }
    }
}
