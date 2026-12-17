
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentSkillDAO {

    // Save selected skill for a student
    public boolean addStudentSkill(int studentId, int skillId) {

        String sql = "INSERT INTO student_skills "
                + "(student_id, skill_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, skillId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error saving student skill!");
            e.printStackTrace();
            return false;
        }
    }

    // Retrieve skills selected by a student
    public ArrayList<Skill> getStudentSkills(int studentId) {

        ArrayList<Skill> skills = new ArrayList<>();

        String sql = "SELECT s.skill_id, s.skill_name "
                + "FROM skills s "
                + "JOIN student_skills ss "
                + "ON s.skill_id = ss.skill_id "
                + "WHERE ss.student_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return skills;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Skill skill = new Skill(
                                rs.getInt("skill_id"),
                                rs.getString("skill_name")
                        );

                        skills.add(skill);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving student skills!");
            e.printStackTrace();
        }

        return skills;
    }
}
