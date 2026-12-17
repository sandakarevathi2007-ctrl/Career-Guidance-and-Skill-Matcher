
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProgressDashboardDAO {

    public void viewDashboard(int studentId) {

        String sql = "SELECT "
                + "COUNT(*) AS total, "
                + "SUM(CASE WHEN status = 'Not Started' THEN 1 ELSE 0 END) AS not_started, "
                + "SUM(CASE WHEN status = 'In Progress' THEN 1 ELSE 0 END) AS in_progress, "
                + "SUM(CASE WHEN status = 'Completed' THEN 1 ELSE 0 END) AS completed "
                + "FROM skill_progress "
                + "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int total = rs.getInt("total");
                int notStarted = rs.getInt("not_started");
                int inProgress = rs.getInt("in_progress");
                int completed = rs.getInt("completed");

                double percentage = 0;

                if (total > 0) {
                    percentage = (completed * 100.0) / total;
                }

                System.out.println("\n===== MY LEARNING DASHBOARD =====");

                System.out.println("Total Skills       : " + total);
                System.out.println("Not Started        : " + notStarted);
                System.out.println("In Progress        : " + inProgress);
                System.out.println("Completed          : " + completed);

                System.out.printf(
                        "Overall Progress   : %.2f%%\n",
                        percentage
                );

            }

        } catch (SQLException e) {
            System.out.println(
                    "Dashboard Error: " + e.getMessage()
            );
        }
    }
}
