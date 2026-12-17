
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CareerProgressReportDAO {

    public void viewCareerProgressReport(int studentId) {

        try (Connection con = DBConnection.getConnection()) {

            // 1. Student Details
            String studentSQL =
                    "SELECT name, email FROM students WHERE student_id = ?";

            try (PreparedStatement ps = con.prepareStatement(studentSQL)) {

                ps.setInt(1, studentId);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("\n===== CAREER PROGRESS REPORT =====");
                    System.out.println("Student Name : " + rs.getString("name"));
                    System.out.println("Email        : " + rs.getString("email"));
                }
            }

            // 2. Selected Skills
            System.out.println("\n===== SELECTED SKILLS =====");

            String skillSQL =
                    "SELECT s.skill_name "
                    + "FROM student_skills ss "
                    + "JOIN skills s ON ss.skill_id = s.skill_id "
                    + "WHERE ss.student_id = ?";

            try (PreparedStatement ps = con.prepareStatement(skillSQL)) {

                ps.setInt(1, studentId);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.println("- " + rs.getString("skill_name"));
                }

                if (!found) {
                    System.out.println("No skills selected.");
                }
            }

            // 3. Recommended Career Roles
            System.out.println("\n===== RECOMMENDED CAREER ROLES =====");

            String roleSQL =
                    "SELECT jr.role_name, sr.match_percentage "
                    + "FROM saved_recommendations sr "
                    + "JOIN job_roles jr ON sr.role_id = jr.role_id "
                    + "WHERE sr.student_id = ? "
                    + "ORDER BY sr.match_percentage DESC";

            try (PreparedStatement ps = con.prepareStatement(roleSQL)) {

                ps.setInt(1, studentId);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                            rs.getString("role_name")
                            + " - "
                            + rs.getDouble("match_percentage")
                            + "%"
                    );
                }

                if (!found) {
                    System.out.println("No saved recommendations found.");
                }
            }

            // 4. Skill Learning Progress
            System.out.println("\n===== SKILL LEARNING PROGRESS =====");

            String progressSQL =
                    "SELECT s.skill_name, sp.status "
                    + "FROM skill_progress sp "
                    + "JOIN skills s ON sp.skill_id = s.skill_id "
                    + "WHERE sp.student_id = ? "
                    + "ORDER BY s.skill_name";

            try (PreparedStatement ps = con.prepareStatement(progressSQL)) {

                ps.setInt(1, studentId);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                            rs.getString("skill_name")
                            + " : "
                            + rs.getString("status")
                    );
                }

                if (!found) {
                    System.out.println("No skill progress recorded.");
                }
            }

            // 5. Career Roadmap Completion
            System.out.println("\n===== CAREER ROADMAP PROGRESS =====");

            String roadmapSQL =
                    "SELECT role_name, COUNT(*) AS total, "
                    + "SUM(CASE WHEN status = 'Completed' "
                    + "THEN 1 ELSE 0 END) AS completed "
                    + "FROM roadmap_progress "
                    + "WHERE student_id = ? "
                    + "GROUP BY role_name";

            try (PreparedStatement ps = con.prepareStatement(roadmapSQL)) {

                ps.setInt(1, studentId);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    int total = rs.getInt("total");
                    int completed = rs.getInt("completed");

                    double percentage = 0;

                    if (total > 0) {
                        percentage = completed * 100.0 / total;
                    }

                    System.out.println(
                            "Career Role : " + rs.getString("role_name")
                    );

                    System.out.println(
                            "Completed   : " + completed + "/" + total
                    );

                    System.out.printf(
                            "Progress    : %.2f%%\n",
                            percentage
                    );
                }

                if (!found) {
                    System.out.println("No career roadmap initialized.");
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Career Report Error: " + e.getMessage()
            );
        }
    }
}
