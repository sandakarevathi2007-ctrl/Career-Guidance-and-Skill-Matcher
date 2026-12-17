
package careerguidance;

public class SkillGuidance {

    public static String getGuidance(String skillName) {

        switch (skillName.toLowerCase()) {

            case "java":
                return "Practice OOP, collections and exception handling.";

            case "python":
                return "Learn Python basics, functions and data structures.";

            case "sql":
                return "Practice SQL queries, joins and subqueries.";

            case "html":
                return "Learn HTML tags, forms and webpage structure.";

            case "css":
                return "Practice styling, layouts and responsive design.";

            case "javascript":
                return "Learn functions, DOM manipulation and events.";

            case "c":
                return "Practice arrays, pointers and functions.";

            case "react":
                return "Learn components, props, state and hooks.";

            case "mysql":
                return "Practice database design and MySQL queries.";

            case "spring boot":
                return "Learn Spring Boot fundamentals and build REST APIs.";

            default:
                return "Explore the fundamentals and build a small project.";
        }
    }
}
