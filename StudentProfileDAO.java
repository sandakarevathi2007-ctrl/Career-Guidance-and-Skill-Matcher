
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentProfileDAO {

    // View Student Profile
    public void viewStudentProfile(int studentId) {

        String sql = "SELECT student_id, name, email "
                + "FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== STUDENT PROFILE =====");

                System.out.println(
                        "Student ID : " + rs.getInt("student_id")
                );

                System.out.println(
                        "Name       : " + rs.getString("name")
                );

                System.out.println(
                        "Email      : " + rs.getString("email")
                );

            } else {

                System.out.println("Student profile not found!");

            }

        } catch (SQLException e) {

            System.out.println(
                    "Profile Error: " + e.getMessage()
            );

        }
    }
}
