
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoadmapProgressDAO {

    // Initialize Career Roadmap
    public void initializeRoadmap(int studentId, String roleName) {

        String[] steps = CareerRoadmap.getRoadmap(roleName);

        if (steps == null || steps.length == 0) {
            System.out.println("No roadmap found for this role!");
            return;
        }

        String sql = "INSERT INTO roadmap_progress "
                + "(student_id, role_name, step_number, "
                + "step_description, status) "
                + "VALUES (?, ?, ?, ?, 'Not Started') "
                + "ON DUPLICATE KEY UPDATE "
                + "step_description = VALUES(step_description)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 0; i < steps.length; i++) {

                ps.setInt(1, studentId);
                ps.setString(2, roleName);
                ps.setInt(3, i + 1);
                ps.setString(4, steps[i]);

                ps.executeUpdate();
            }

            System.out.println("Roadmap initialized successfully!");

        } catch (SQLException e) {
            System.out.println(
                    "Error initializing roadmap: " + e.getMessage()
            );
        }
    }

    // Update Roadmap Step Status
    public void updateStepStatus(int studentId, String roleName,
                                 int stepNumber, String status) {

        if (!status.equals("Not Started")
                && !status.equals("In Progress")
                && !status.equals("Completed")) {

            System.out.println("Invalid status!");
            return;
        }

        String sql = "UPDATE roadmap_progress "
                + "SET status = ? "
                + "WHERE student_id = ? "
                + "AND role_name = ? "
                + "AND step_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, studentId);
            ps.setString(3, roleName);
            ps.setInt(4, stepNumber);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Roadmap step updated successfully!"
                );
            } else {
                System.out.println("Roadmap step not found!");
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error updating roadmap: " + e.getMessage()
            );
        }
    }

    // View Roadmap Progress with Learning Resources
    public void viewRoadmapProgress(int studentId, String roleName) {

        String sql = "SELECT step_number, step_description, status "
                + "FROM roadmap_progress "
                + "WHERE student_id = ? AND role_name = ? "
                + "ORDER BY step_number";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, roleName);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== CAREER ROADMAP PROGRESS =====");
            System.out.println("Career Role: " + roleName);

            boolean found = false;

            while (rs.next()) {

                found = true;

                int stepNumber = rs.getInt("step_number");
                String description =
                        rs.getString("step_description");
                String status = rs.getString("status");

                System.out.println("\nStep " + stepNumber);
                System.out.println("Task   : " + description);
                System.out.println("Status : " + status);

                String resource =
                        RoadmapResources.getResource(description);

                System.out.println("Learning Resource: " + resource);
            }

            if (!found) {
                System.out.println(
                        "No roadmap progress found."
                );
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error viewing roadmap: " + e.getMessage()
            );
        }
    }
}
