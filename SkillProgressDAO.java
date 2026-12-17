
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SkillProgressDAO {

    // Add skill progress
    public void addProgress(int studentId, int skillId) {

        String sql = "INSERT INTO skill_progress "
                   + "(student_id, skill_id, status) "
                   + "VALUES (?, ?, 'Not Started') "
                   + "ON DUPLICATE KEY UPDATE "
                   + "status = status";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, skillId);

            ps.executeUpdate();

            System.out.println("Skill progress initialized successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding progress: " + e.getMessage());
        }
    }

    // Update skill status
    public void updateProgress(int studentId, int skillId,
                               String status) {

        if (!status.equals("Not Started")
                && !status.equals("In Progress")
                && !status.equals("Completed")) {

            System.out.println("Invalid status!");
            return;
        }

        String sql = "UPDATE skill_progress "
                   + "SET status = ? "
                   + "WHERE student_id = ? AND skill_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, studentId);
            ps.setInt(3, skillId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Skill progress updated successfully!");
            } else {
                System.out.println("Skill progress record not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating progress: " + e.getMessage());
        }
    }

    // View skill progress
    public void viewProgress(int studentId) {

        String sql = "SELECT s.skill_name, sp.status "
                   + "FROM skill_progress sp "
                   + "JOIN skills s ON sp.skill_id = s.skill_id "
                   + "WHERE sp.student_id = ? "
                   + "ORDER BY s.skill_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== SKILL PROGRESS =====");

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
                System.out.println("No skill progress found.");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing progress: " + e.getMessage());
        }
    }
}
