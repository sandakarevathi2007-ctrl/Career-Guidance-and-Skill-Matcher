
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.Comparator;

public class RecommendationDAO {

    // Generate career recommendations
    public void generateRecommendations(int studentId) {

        StudentSkillDAO studentDAO = new StudentSkillDAO();
        JobRoleDAO roleDAO = new JobRoleDAO();

        ArrayList<Skill> studentSkills =
                studentDAO.getStudentSkills(studentId);

        ArrayList<JobRole> roles =
                roleDAO.getAllJobRoles();

        Set<Integer> studentSkillIds = new HashSet<>();

        for (Skill skill : studentSkills) {
            studentSkillIds.add(skill.getSkillId());
        }

        ArrayList<String[]> recommendations =
                new ArrayList<>();

        System.out.println("\n===== CAREER RECOMMENDATIONS =====");

        String sql = "INSERT INTO saved_recommendations "
                + "(student_id, role_id, match_percentage) "
                + "VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "match_percentage = VALUES(match_percentage)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                for (JobRole role : roles) {

                    ArrayList<Skill> requiredSkills =
                            roleDAO.getRequiredSkills(role.getRoleId());

                    if (requiredSkills.isEmpty()) {
                        continue;
                    }

                    int matchedSkills = 0;

                    ArrayList<String> missingSkills =
                            new ArrayList<>();

                    StringBuilder guidance =
                            new StringBuilder();

                    for (Skill skill : requiredSkills) {

                        if (studentSkillIds.contains(
                                skill.getSkillId())) {

                            matchedSkills++;

                        } else {

                            missingSkills.add(
                                    skill.getSkillName());

                            guidance.append("\n- ")
                                    .append(skill.getSkillName())
                                    .append(": ")
                                    .append(SkillGuidance.getGuidance(
                                            skill.getSkillName()));
                        }
                    }

                    double percentage =
                            (matchedSkills * 100.0)
                            / requiredSkills.size();

                    ps.setInt(1, studentId);
                    ps.setInt(2, role.getRoleId());
                    ps.setDouble(3, percentage);

                    ps.executeUpdate();

                    recommendations.add(new String[]{
                        String.valueOf(percentage),
                        role.getRoleName(),
                        missingSkills.toString(),
                        guidance.toString()
                    });
                }
            }

            // Sort recommendations by highest percentage
            recommendations.sort(
                    Comparator.comparingDouble(
                            (String[] r) ->
                                    Double.parseDouble(r[0])
                    ).reversed()
            );

            // Display recommendations, guidance and roadmap
            for (String[] r : recommendations) {

                System.out.println("\n================================");

                System.out.println("Job Role: " + r[1]);

                System.out.printf(
                        "Match Percentage: %.2f%%%n",
                        Double.parseDouble(r[0])
                );

                System.out.println(
                        "Missing Skills: " + r[2]);

                if (r[2].equals("[]")) {

                    System.out.println(
                            "You have all the required skills!");

                } else {

                    System.out.println(
                            "\nRecommended Learning:");

                    System.out.println(r[3]);
                }

                // Display Career Roadmap
                System.out.println(
                        "\n===== CAREER ROADMAP =====");

                String[] roadmap =
                        CareerRoadmap.getRoadmap(r[1]);

                for (int i = 0; i < roadmap.length; i++) {

                    System.out.println(
                            (i + 1) + ". " + roadmap[i]);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error generating recommendations!");

            e.printStackTrace();
        }
    }

    // View previously saved recommendations
    public void viewSavedRecommendations(int studentId) {

        String sql = "SELECT jr.role_name, sr.match_percentage "
                + "FROM saved_recommendations sr "
                + "JOIN job_roles jr ON sr.role_id = jr.role_id "
                + "WHERE sr.student_id = ? "
                + "ORDER BY sr.match_percentage DESC";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    System.out.println(
                            "\n===== SAVED RECOMMENDATIONS =====");

                    boolean found = false;

                    while (rs.next()) {

                        found = true;

                        System.out.println("\nJob Role: "
                                + rs.getString("role_name"));

                        System.out.printf(
                                "Match Percentage: %.2f%%%n",
                                rs.getDouble("match_percentage"));
                    }

                    if (!found) {
                        System.out.println(
                                "No saved recommendations found.");
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Error viewing saved recommendations!");

            e.printStackTrace();
        }
    }
}
