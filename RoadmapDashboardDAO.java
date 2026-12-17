
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoadmapDashboardDAO {

    public void viewRoadmapDashboard(int studentId,
                                     String roleName) {

        String sql = "SELECT "
                + "COUNT(*) AS total, "
                + "SUM(CASE WHEN status = 'Not Started' "
                + "THEN 1 ELSE 0 END) AS not_started, "
                + "SUM(CASE WHEN status = 'In Progress' "
                + "THEN 1 ELSE 0 END) AS in_progress, "
                + "SUM(CASE WHEN status = 'Completed' "
                + "THEN 1 ELSE 0 END) AS completed "
                + "FROM roadmap_progress "
                + "WHERE student_id = ? AND role_name = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setString(2, roleName);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int total = rs.getInt("total");
                int notStarted = rs.getInt("not_started");
                int inProgress = rs.getInt("in_progress");
                int completed = rs.getInt("completed");

                double percentage = 0;

                if (total > 0) {
                    percentage = completed * 100.0 / total;
                }

                System.out.println(
                        "\n===== ROADMAP LEARNING DASHBOARD ====="
                );

                System.out.println("Career Role        : " + roleName);
                System.out.println("Total Steps        : " + total);
                System.out.println("Not Started        : " + notStarted);
                System.out.println("In Progress        : " + inProgress);
                System.out.println("Completed          : " + completed);

                System.out.printf(
                        "Roadmap Progress   : %.2f%%\n",
                        percentage
                );
            }

        } catch (SQLException e) {
            System.out.println(
                    "Roadmap Dashboard Error: " + e.getMessage()
            );
        }
    }
}
