
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class JobRoleDAO {

    // Retrieve all job roles
    public ArrayList<JobRole> getAllJobRoles() {

        ArrayList<JobRole> roles = new ArrayList<>();

        String sql = "SELECT * FROM job_roles";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return roles;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    JobRole role = new JobRole(
                            rs.getInt("role_id"),
                            rs.getString("role_name"),
                            rs.getString("description")
                    );

                    roles.add(role);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving job roles!");
            e.printStackTrace();
        }

        return roles;
    }

    // Retrieve required skills for a job role
    public ArrayList<Skill> getRequiredSkills(int roleId) {

        ArrayList<Skill> skills = new ArrayList<>();

        String sql = "SELECT s.skill_id, s.skill_name "
                + "FROM skills s "
                + "JOIN role_skills rs "
                + "ON s.skill_id = rs.skill_id "
                + "WHERE rs.role_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return skills;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, roleId);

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
            System.out.println("Error retrieving required skills!");
            e.printStackTrace();
        }

        return skills;
    }
}
